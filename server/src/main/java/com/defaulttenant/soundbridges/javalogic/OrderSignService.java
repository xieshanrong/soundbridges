package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import org.apache.commons.codec.digest.DigestUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.*;

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class OrderSignService {
    /**
    * 入口方法编写说明：入口方法是当低代码逻辑调用扩展逻辑时，会被调用的Java方法
    * 1、需要和扩展逻辑名称保持一致，入参名称、数据类型、顺序，返回值类型和左侧树节点定义的参数保持一致；
    * 2、不支持static方法。
    *
    * NASL类型和Java类型匹配关系：
    * NASL：Boolean， Java：java.lang.Boolean
    * NASL：Integer， Java：java.lang.Long
    * NASL：String，      Java：java.lang.String
    * NASL：Time，        Java：java.time.LocalTime
    * NASL：Date，        Java：java.time.LocalDate
    * NASL：DateTime，    Java：java.time.ZonedDateTime
    * NASL：Decimal， Java：java.math.BigDecimal
    * NASL：List，        Java：java.util.List
    * NASL：Map，     Java：java.util.Map
    *
    */
    private static final Logger log = LoggerFactory.getLogger("LCAP_EXTENSION_LOGGER");
    
    public  String orderSign(String jsonString,String traceId,String reqTime,String key){
        // 1. 将JSON字符串转换为Map
        try{
            // 1. 将JSON字符串转换为Map
            Map<String, Object> sortedMap = convertJsonToSortedMap(jsonString);

            // 2. 将排序后的Map转换为字符串
            String bodyStr = mapToSortedString(sortedMap);

            String signStr = traceId + reqTime + key + bodyStr;
            log.info("订购签名加密前：{}",signStr);
            String signature = DigestUtils.md5Hex(signStr);
            String signatureUpper = signature.toUpperCase();
            log.info("订购签名加密后：{}",signatureUpper);
            return signatureUpper;
        }catch (Exception e){

        }
        return null;
    }

     // 将JSON字符串转换为排序后的Map
    public static Map<String, Object> convertJsonToSortedMap(String jsonString) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();

        // 将JSON字符串转换为Map
        Map<String, Object> map = objectMapper.readValue(
                jsonString,
                new TypeReference<Map<String, Object>>() {}
        );

        // 递归排序Map中的所有键
        return sortMapRecursively(map);
    }

    // 递归排序Map
    public static Map<String, Object> sortMapRecursively(Map<String, Object> map) {
        // 使用TreeMap按key排序
        Map<String, Object> sortedMap = new TreeMap<>(map);

        // 遍历所有值，递归处理嵌套的Map和List
        for (Map.Entry<String, Object> entry : sortedMap.entrySet()) {
            Object value = entry.getValue();

            if (value instanceof Map) {
                // 如果是Map，递归排序
                Map<String, Object> nestedMap = (Map<String, Object>) value;
                entry.setValue(sortMapRecursively(nestedMap));
            } else if (value instanceof List) {
                // 如果是List，遍历每个元素
                List<Object> list = (List<Object>) value;
                List<Object> sortedList = new ArrayList<>();

                for (Object item : list) {
                    if (item instanceof Map) {
                        // 如果List中的元素是Map，递归排序
                        sortedList.add(sortMapRecursively((Map<String, Object>) item));
                    } else {
                        sortedList.add(item);
                    }
                }
                entry.setValue(sortedList);
            }
        }

        return sortedMap;
    }

    // 将Map转换为排序后的字符串
    public static String mapToSortedString(Map<String, Object> map) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();

        // 使用ObjectMapper的writerWithDefaultPrettyPrinter()可以格式化输出
        // 使用writeValueAsString获取紧凑的JSON字符串
        return objectMapper.writeValueAsString(map);
    }
}