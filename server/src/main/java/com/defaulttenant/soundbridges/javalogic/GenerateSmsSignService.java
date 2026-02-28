package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.codec.digest.DigestUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class GenerateSmsSignService {

    private static final Logger log = LoggerFactory.getLogger("LCAP_EXTENSION_LOGGER");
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
    public String generateSmsSign(String jsonStr) {
        String md5 = null;
        // 1. 解析JSON字符串
        try{
            log.info("发送短信原始string：{}",jsonStr);
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> map = mapper.readValue(jsonStr, Map.class);

            // 获取app_secret并从map中移除（不参与排序拼接）
            String appSecret = (String) map.get("app_secret");

            // 2. 移除不需要参与签名的参数
            map.remove("sign_code");
            map.remove("sign_method");

            // 3. 对参数名称进行自然排序
            List<String> keyList = new ArrayList<>(map.keySet());
            Collections.sort(keyList);

            // 4. 构建待签名字符串
            StringBuilder sb = new StringBuilder();
            for (String key : keyList) {
                Object value = map.get(key);
                // 如果值为null，只拼接字段名
                sb.append(key);
                if (value != null) {
                    sb.append(value);
                }
            }

            String signString = sb.toString();
            log.info("发送短信加密前：{}",signString);

            // 6. 计算MD5并转为大写
            md5 = DigestUtils.md5Hex(signString).toUpperCase();
            log.info("发送短信加密后：{}",md5);
        }catch (Exception e){
            log.error("发送短信加密失败：{}",e);
        }
        return md5;
    }
}