package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类
import org.springframework.beans.factory.annotation.Value;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.apache.commons.codec.binary.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class AesDecryptByEcbService {

    private static final Logger log = LoggerFactory.getLogger("LCAP_EXTENSION_LOGGER");

    private static final String ALGORITHM = "AES";
    
    private static final String TRANSFORMATION = "AES/ECB/PKCS5Padding";

    @Value("${custom.trainingPlatformAesKey}")
    private String trainingPlatformAesKey;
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
    public String aesDecryptByEcb(String plainText) {
        try{
            byte[] keybBytes = encrypt2MD5toByte16(trainingPlatformAesKey);
            byte[] debase64Bytes = Base64.decodeBase64(plainText);
            return new String(decrypt(debase64Bytes, keybBytes));
        }catch (Exception e){
            
        }
        return null;
    }

    private static byte[] decrypt(byte[] text, byte[] key) throws GeneralSecurityException {
        SecretKeySpec aesKey = new SecretKeySpec(key, ALGORITHM);

        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, aesKey);
        return cipher.doFinal(text);
    }

    public static byte[] encrypt2MD5toByte16(String input) throws GeneralSecurityException {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }

        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(input.getBytes(java.nio.charset.StandardCharsets.UTF_8));

            // MD5本来就是16字节，直接返回
            return digest;

        } catch (NoSuchAlgorithmException e) {
            throw new GeneralSecurityException("MD5 algorithm not available", e);
        } catch (Exception e) {
            throw new GeneralSecurityException("MD5 encryption failed", e);
        }
    }
}