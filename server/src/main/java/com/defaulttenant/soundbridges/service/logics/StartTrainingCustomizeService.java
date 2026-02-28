package com.defaulttenant.soundbridges.service.logics; 

import com.cola.backendTracking.api.LogApi; 
import com.cola.backendTracking.model.LogParam; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.defaulttenant.soundbridges.domain.structure.BackendLogParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.UnifiedResponseStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfQueryUserModelsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfStartTrainingStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.QueryUserModelsRspStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.repository.StartTrainingCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserModelSetEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class StartTrainingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private QueryUserModelsRequestCustomizeService queryUserModelsRequestCustomizeService;

    @Autowired
    private StartTrainingRequestCustomizeService startTrainingRequestCustomizeService;

    @Autowired
    private StartTrainingCustomizeServiceMapper startTrainingCustomizeServiceMapper;

    @Autowired
    private UserModelSetEntityService userModelSetEntityService;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private LogApi logApi;

    public UnifiedResponseStructure startTraining(String ph, String trainModelName, Long modelSetId) {
        ApiReturnOfQueryUserModelsStructure queryUserModelRsp = new ApiReturnOfQueryUserModelsStructure();
        List<QueryUserModelsRspStructure> modelList = new ArrayList<>();
        List<QueryUserModelsRspStructure> filterModel = new ArrayList<>();
        String model = "";
        ApiReturnOfStartTrainingStructure rsp = new ApiReturnOfStartTrainingStructure();
        List<UserModelSetEntity> userModelList = new ArrayList<>();
        UserModelSetEntity userModel = new UserModelSetEntity();
        String reqTime = "";
        BackendLogParamStructure backendLogParam = new BackendLogParamStructure();
        LogParam logParam = new LogParam();
        UnifiedResponseStructure result = new UnifiedResponseStructure();
        reqTime = timestampService.timestamp(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("模型训练请求时间戳：")).append(Buildins.function().toString(reqTime)).toString()));
        if (Buildins.function().hasValue(ph)) {
            queryUserModelRsp = queryUserModelsRequestCustomizeService.queryUserModelsRequest(ph); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("训练模型开始为：")).append(Buildins.function().toString(ph)).append(Buildins.function().toString("，查询基准模型id为：")).append(Buildins.function().toString(JacksonUtils.toJson(queryUserModelRsp))).toString()));
            if ((Buildins.function().equals(queryUserModelRsp.code, 0L))) {
                modelList = queryUserModelRsp.body.results; 
                if (Buildins.function().hasValue(modelList)) {
                    filterModel = Buildins.function().listFilter(modelList, (item) -> (Buildins.function().equals(item.modelType, 1L))); 
                    if (Buildins.function().hasValue(filterModel)) {
                        model = Buildins.function().listHead(filterModel).id; 
                        rsp = startTrainingRequestCustomizeService.startTrainingRequest(ph, model, trainModelName); 
                        userModelList = Buildins.function().listTransform(startTrainingCustomizeServiceMapper.getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(modelSetId), (item) -> item.userModelSet); 
                        if (Buildins.function().hasValue(userModelList)) {
                            userModel = Buildins.function().listHead(userModelList); 
                            if ((Buildins.function().equals(rsp.code, 0L))) {
                                userModel.taskId = rsp.body.taskId; 
                                userModelSetEntityService.update(userModel, Arrays.asList("id", "taskId", "updatedTime"));
                            } else {
                                userModelSetEntityService.delete(userModel.id);
                            } 

                        } else {
                        } 

                        result.code = rsp.code; 
                        result.msg = rsp.errMsg; 

                    } else {
                        result.code = 1L; 
                        result.msg = "用户基准模型为空"; 

                    } 

                } else {
                    result.code = 1L; 
                    result.msg = "用户模型查询为空"; 

                } 

            } else {
                result.code = 1L; 
                result.msg = "用户基准模型查询失败"; 

            } 

        } else {
            result.code = 1L; 
            result.msg = "手机号不能为空"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("训练模型开始为：")).append(Buildins.function().toString(ph)).append(Buildins.function().toString("，响应前端：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        LCAP_LOGGER.info(Buildins.function().toString("模型训练接口：埋点开始------------------------------"));
        backendLogParam.logTime = Buildins.function().fromString(timestampService.timestamp(), Long.class); 
        backendLogParam.reqMethod = GlobalContext.getSessionVariable().httpRequest.requestMethod; 
        backendLogParam.reqPath = "/api/lcplogics/createUserSubtask"; 
        backendLogParam.url = GlobalContext.getSessionVariable().httpRequest.requestURL; 
        backendLogParam.traceId = HttpRequestHandler.getCookie("authorization").value; 
        backendLogParam.responseTime = (Buildins.function().fromString(timestampService.timestamp(), Long.class) - Buildins.function().fromString(reqTime, Long.class)); 
        backendLogParam.statusCode = result.code; 
        backendLogParam.serviceName = "模型训练服务"; 
        backendLogParam.errorCode = Buildins.function().toString(result.code); 
        backendLogParam.userUniqueId = aesDecService.aesDec(ph); 
        backendLogParam.clientIp = GlobalContext.getSessionVariable().httpRequest.remoteIp; 
        backendLogParam.eventDataStr = GlobalContext.getSessionVariable().httpRequest.body; 

        logParam.reqMethod = backendLogParam.reqMethod; 
        logParam.reqPath = backendLogParam.reqPath; 
        logParam.url = backendLogParam.url; 
        logParam.protocol = backendLogParam.protocol; 
        logParam.traceId = backendLogParam.traceId; 
        logParam.statusCode = LogicCallUtils.toDependenceType((backendLogParam.statusCode)); 

        logParam.serviceName = backendLogParam.serviceName; 
        logParam.errorCode = backendLogParam.errorCode; 
        logParam.userUniqueId = backendLogParam.userUniqueId; 
        logParam.userUniqueIdType = backendLogParam.userUniqueIdType; 
        logParam.eventDataStr = backendLogParam.eventDataStr; 
        logParam.responseTime = backendLogParam.responseTime; 
        logParam.clientIp = backendLogParam.clientIp; 
        logParam.event = "startTraining"; 
        logParam.eventName = "模型训练"; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("模型训练接口：logParam值是--")).append(Buildins.function().toString(logParam)).toString()));
        logApi.log(logParam);
        LCAP_LOGGER.info(Buildins.function().toString("模型训练接口：埋点结束------------------------------"));
        return result;
    } 

}
