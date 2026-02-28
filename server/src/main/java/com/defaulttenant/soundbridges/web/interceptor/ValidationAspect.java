package com.defaulttenant.soundbridges.web.interceptor;

import com.defaulttenant.soundbridges.exception.HttpCodeException;
import com.defaulttenant.soundbridges.util.*;
import com.defaulttenant.soundbridges.web.validation.ValidationRule;
import com.defaulttenant.soundbridges.web.validation.Validator;
import com.defaulttenant.soundbridges.dataservice.ValidationMetaDataService;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.lang.reflect.*;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import java.util.*;

@Aspect
@Component
public class ValidationAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(ValidationAspect.class);
    private static final String CALL_LOGIC_UUID_HEADER = "lcap-calllogic-uuid";
    private static final boolean onDemandInterfaceGeneration = true;

    @Pointcut("@annotation(org.springframework.web.bind.annotation.RequestMapping) || " +
            "@annotation(org.springframework.web.bind.annotation.GetMapping) || " +
            "@annotation(org.springframework.web.bind.annotation.PostMapping) || " +
            "@annotation(org.springframework.web.bind.annotation.DeleteMapping) || " +
            "@annotation(org.springframework.web.bind.annotation.PatchMapping) || " +
            "@annotation(org.springframework.web.bind.annotation.PutMapping)")
    public void validatePointcut() {
        // Method is empty as this is just a Pointcut, the implementations are in the advices.
    }

    @Resource
    private ValidationMetaDataService validationMetaDataService;

    @Around("validatePointcut()")
    public Object validateAround(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        // 没有参数 无需验证规则
        if (null == methodSignature.getParameterNames() || methodSignature.getParameterNames().length == 0) {
            LOGGER.info("no parameter need to be validated for method: {}",
                    methodSignature.getDeclaringType() + "." + methodSignature.getMethod().getName() + "()");
            return joinPoint.proceed();
        }
        String path = getPath(methodSignature);
        // 获取对应的验证规则数据
        Map<String, Map<String, List<ValidationRule>>> urlValidationMap = getValidationRuleMap();
        // 没有对应的验证规则不校验
        if (urlValidationMap == null) {
            return joinPoint.proceed();
        }
        Map<String, List<ValidationRule>> callLogicValidationMap = urlValidationMap.get(path);
        if (callLogicValidationMap == null || callLogicValidationMap.isEmpty()) {
            return joinPoint.proceed();
        }

        String callLogicUuid = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest().getHeader(CALL_LOGIC_UUID_HEADER);
        if (path.startsWith("/rest")) {
            callLogicUuid = "";
        }
        List<ValidationRule> validationRules = callLogicValidationMap.get(callLogicUuid);
        if (null == validationRules && onDemandInterfaceGeneration) {
            throw new HttpCodeException(400, "invalid request");
        }
        // 没有找到对应的校验规则，跳过
        if (validationRules == null || validationRules.isEmpty()) {
            return joinPoint.proceed();
        }

        Map<String, Object> params = new HashMap<>(joinPoint.getArgs().length);
        for (int i = 0; i < methodSignature.getParameterNames().length; i++) {
            params.put(methodSignature.getParameterNames()[i], joinPoint.getArgs()[i]);
        }

        // 处理默认值
        Object[] withDefaultValueParams = handleDefaultValue(joinPoint, path, methodSignature, params);
        validate(validationRules, params);
        if (withDefaultValueParams != null && withDefaultValueParams.length > 0) {
            return joinPoint.proceed(withDefaultValueParams);
        } else {
            return joinPoint.proceed();
        }

    }

    private static Object[] handleDefaultValue(ProceedingJoinPoint joinPoint, String path, MethodSignature methodSignature, Map<String, Object> params) throws IllegalAccessException, InvocationTargetException {
        Object[] withDefaultValueParams = null;
        // 参数数量大于0，才处理默认值
        if (joinPoint.getArgs().length > 0) {
            // 开放接口对应的Controller
            boolean restController = path.startsWith("/rest");
            // 逻辑对应的Controller
            boolean logicController = path.startsWith("/api");
            // 目前只有这两类Controller可以设置规则校验
            if (logicController || restController) {
                Class<?> controllerClass = methodSignature.getDeclaringType();
                Field[] declaredFields = controllerClass.getDeclaredFields();
                Field serviceField = null;
                for (Field declaredField : declaredFields) {
                    if (declaredField.getName().endsWith("CustomizeService")) {
                        serviceField = declaredField;
                        break;
                    }
                }
                if (serviceField != null) {
                    ReflectionUtils.makeAccessible(serviceField);
                    Class<?> serviceClass = serviceField.getType();
                    Object serviceInstance = serviceField.get(joinPoint.getTarget());
                    Method[] serviceMethods = serviceClass.getDeclaredMethods();
                    // 获取处理默认值的方法
                    Method handleDefaultValueMethod = null;
                    for (Method method : serviceMethods) {
                        // 开放接口
                        if (restController && method.getName().endsWith("ValidateRestDefaultValue")) {
                            handleDefaultValueMethod = method;
                            break;
                        } else if (!restController && method.getName().endsWith("ValidateDefaultValue")) {
                            // 逻辑接口
                            handleDefaultValueMethod = method;
                            break;
                        }
                    }
                    if (handleDefaultValueMethod != null) {
                        // 获取开放接口默认值
                        if (restController) {
                            Object invoked = handleDefaultValueMethod.invoke(serviceInstance, joinPoint.getArgs());
                            if (invoked instanceof Map) {
                                // 处理默认值一定返回 Map<String, Object>
                                Map<String, Object> defaultValues = (Map<String, Object>) invoked;
                                if (!defaultValues.isEmpty()) {
                                    params.putAll(defaultValues);
                                    withDefaultValueParams = defaultValues.values().toArray();
                                }
                            }
                        } else {
                            // 获取逻辑接口默认值
                            handleDefaultValueMethod.invoke(serviceInstance, joinPoint.getArgs()[0]);
                        }
                    }
                }
            }
        }
        return withDefaultValueParams;
    }

    private Map<String, Map<String, List<ValidationRule>>> getValidationRuleMap() {
        return validationMetaDataService.getData(10);
    }

    private String getPath(MethodSignature methodSignature) {
        String path = "";
        Method controllerMethod = methodSignature.getMethod();
        // Controller 中requestMapping一定不为空
        RequestMapping requestMapping = AnnotationUtils.findAnnotation(controllerMethod, RequestMapping.class);
        if (requestMapping == null) {
            return path;
        }
        String[] requestPath = requestMapping.path();
        // 说明直接使用的RequestMapping,目前系统使用的是GetMapping、PostMapping等，为后续做兼容
        if (requestPath.length > 0) {
            path = requestPath[0];
            RequestMethod[] method = requestMapping.method();
            if (method.length > 0) {
                path = path + ":" + method[0].name();
            }
            return path;
        }
        // 处理 GetMapping、PostMapping等
        RequestMethod[] requestMethods = requestMapping.method();
        if (requestMethods.length == 0) {
            return path;
        }
        RequestMethod requestMethod = requestMethods[0];
        switch (requestMethod) {
            case GET:
                GetMapping getMapping = AnnotationUtils.findAnnotation(controllerMethod, GetMapping.class);
                if (getMapping == null || getMapping.path().length == 0) {
                    return path;
                }
                path = getMapping.path()[0] + ":" + RequestMethod.GET;
                break;
            case POST:
                PostMapping postMapping = AnnotationUtils.findAnnotation(controllerMethod, PostMapping.class);
                if (postMapping == null || postMapping.path().length == 0) {
                    return path;
                }
                path = postMapping.path()[0] + ":" + RequestMethod.POST;
                break;
            case PUT:
                PutMapping putMapping = AnnotationUtils.findAnnotation(controllerMethod, PutMapping.class);
                if (putMapping == null || putMapping.path().length == 0) {
                    return path;
                }
                path = putMapping.path()[0] + ":" + RequestMethod.PUT;
                break;
            case DELETE:
                DeleteMapping deleteMapping = AnnotationUtils.findAnnotation(controllerMethod, DeleteMapping.class);
                if (deleteMapping == null || deleteMapping.path().length == 0) {
                    return path;
                }
                path = deleteMapping.path()[0] + ":" + RequestMethod.DELETE;
                break;
            case PATCH:
                PatchMapping patchMapping = AnnotationUtils.findAnnotation(controllerMethod, PatchMapping.class);
                if (patchMapping == null || patchMapping.path().length == 0) {
                    return path;
                }
                path = patchMapping.path()[0] + ":" + RequestMethod.PATCH;
                break;
            default:
                break;
        }
        return path;
    }

    private void validate(List<ValidationRule> validationRules, Map<String, Object> params) {
        List<Validator> validators = new ArrayList<>();
        for (ValidationRule validationRule : validationRules) {
            Map<String, Object> argvMap = Collections.emptyMap();
            String validateArgs = validationRule.getArgvs();
            if (!StringUtils.isEmpty(validateArgs)) {
                validateArgs = validateArgs.replace("\\\"", "\"");
                argvMap = JacksonUtils.fromJson(validateArgs, Map.class);
            }

            Validator validator = new Validator.ValidationRuleBuilder(validationRule.getValue())
                    .withTarget(validationRule.getTargetName())
                    .withArgument(argvMap)
                    .withErrorMsg(validationRule.getErrorMsg())
                    .build();
            validators.add(validator);

            boolean isSuccess = true;
            try {
                isSuccess = validator.validate(params);
            } catch (Exception e) {
                LOGGER.error("validate error", e);
                throw new HttpCodeException(400, validator.errorMsg(params));
            }

            if (!isSuccess) {
                throw new HttpCodeException(400, validator.errorMsg(params));
            }
        }
    }
}
