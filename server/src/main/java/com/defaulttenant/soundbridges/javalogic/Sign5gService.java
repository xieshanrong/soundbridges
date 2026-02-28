package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.apache.commons.codec.digest.DigestUtils;
// import com.alibaba.fastjson.JSONObject;
// import com.alibaba.fastjson.serializer.SerializerFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.util.StringUtils;

import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.*;
import java.util.Locale;
import java.nio.charset.StandardCharsets;
import java.util.*;

//TODO：可在此处引入通用的工具类
/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class Sign5gService {

    private static final Logger log = LoggerFactory.getLogger("LCAP_EXTENSION_LOGGER");
    	public static final String ALGORITHM_HMACSHA256 = "HmacSHA256";
        // public static final SerializerFeature SERIALIZER_FEATURE = SerializerFeature.MapSortField;
          private final static String[] hexDigits = { "0", "1", "2", "3", "4", "5",
            "6", "7", "8", "9", "a", "b", "c", "d", "e", "f" };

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
   public  String sign5g(String nonce,String encryptNonce,String phoneNo, String secretKey,String encryptName,String idNumber) {
        try {
      
              // 使用Jackson构建JSON对象，并实现排序功能
            ObjectMapper objectMapper = new ObjectMapper();
            // 创建TreeMap确保键按字母顺序排序
            Map<String, String> sortedMap = new TreeMap<>();
              if(!StringUtils.isEmpty(idNumber)){
                 sortedMap.put("identifyCardNO", idNumber);
            }
            sortedMap.put("nonce", nonce);
            sortedMap.put("encryptNonce", encryptNonce);
            sortedMap.put("name", encryptName);
            sortedMap.put("phoneNo", phoneNo);
            
            // 将排序后的Map转换为JSON字符串
            String preSign = objectMapper.writeValueAsString(sortedMap);
             
            SecretKey key = new SecretKeySpec(secretKey.getBytes("UTF-8"), ALGORITHM_HMACSHA256);
            Mac mac = Mac.getInstance(ALGORITHM_HMACSHA256);
            mac.init(key);
            mac.update(preSign.getBytes("utf-8"));
            byte[] out = mac.doFinal();

            String hexString = byteArrayToHexString(out);
            return hexString.toUpperCase(Locale.ENGLISH);
        } catch (Exception e) {
            log.error("计算签名失败", e);
        }
        return null;
    }
    
    /**
     * 将一个字节转化成十六进制形式的字符串
     * @param b 字节数组
     * @return 字符串
     */
    private static String byteToHexString(byte b) {
        int ret = b;
        //System.out.println("ret = " + ret);
        if (ret < 0) {
            ret += 256;
        }
        int m = ret / 16;
        int n = ret % 16;
        return hexDigits[m] + hexDigits[n];
    }

    /**
     * 转换字节数组为十六进制字符串
     * @param bytes 字节数组
     * @return 十六进制字符串
     */
    private static String byteArrayToHexString(byte[] bytes) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < bytes.length; i++) {
            sb.append(byteToHexString(bytes[i]));
        }
        return sb.toString();
    }

}