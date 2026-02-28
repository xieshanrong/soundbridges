package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
//TODO：可在此处引入通用的工具类

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class AesDecFrontService {

    @Value("${custom.frontEndEncryption}")
    private  String KEY ;
    @Value("${custom.frontEndvi}")
    private   String IV ;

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
     public String aesDecFront(String encryptedData) {
         log.info("aesDecFront text:{}",KEY,IV,encryptedData);
        //TODO：此处可编写自定义Java代码
        try {
            // 将 key 和 iv 转换为 UTF-8 编码的字节数组
            byte[] keyBytes = KEY.getBytes("UTF-8");
            byte[] ivBytes = IV.getBytes("UTF-8");

            // 创建 AES 的密钥和偏移量
            SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");
            IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

            // 初始化解密 Cipher
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec);

            // 解密数据（Base64 解码后再解密）
            byte[] encryptedBytes = Base64.getDecoder().decode(encryptedData);
            byte[] original = cipher.doFinal(encryptedBytes);
            String ss = new String(original, "UTF-8");

            log.info("original ", ss);
            // 返回解密后的字符串
            return new String(original, "UTF-8");
        } catch (Exception e) {
            log.error("e ", e);
            // 打印错误日志并返回空字符串或其他错误标识
            return null; 
        }
    }
}