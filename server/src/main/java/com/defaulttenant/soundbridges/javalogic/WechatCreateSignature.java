package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.security.MessageDigest;
import java.util.*;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
//TODO：可在此处引入通用的工具类

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class WechatCreateSignature {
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
    // private static final Logger log = LoggerFactory.getLogger(WechatCreateSignature.class);

    @Value("${custom.miniProgramAppId}")
    private String miniProgramAppId;

    public Map<String, String> wechatCreateSignature(String url, String jsapiTicket ){
        // 1. 获取access_token和jsapi_ticket（需缓存，避免频繁调用微信接口）

        // 2. 生成noncestr和timestamp
        String noncestr = UUID.randomUUID().toString().replace("-", "");
        String timestamp = String.valueOf(System.currentTimeMillis() / 1000);


        String originalUrl = null;
        try {
            originalUrl = URLDecoder.decode(url, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }

        log.info("微信 --看看换回来的 Mapdto3 url: {}",url);
        log.info("微信 --看看换回来的 Mapdto3 originalUrl: {}",originalUrl);
        log.info("微信 --看看换回来的 Mapdto3 jsapiTicket: {}",jsapiTicket);
        
        // 3. 拼接字符串（字典序排序）
        String[] params = new String[]{
                "jsapi_ticket=" + jsapiTicket,
                "noncestr=" + noncestr,
                "timestamp=" + timestamp,
                "url=" + originalUrl // 前端传入的URL（需和前端一致，去除#后的部分）
        };
        Arrays.sort(params); // 字典序排序
        String str = String.join("&", params);

        // 4. SHA1加密生成signature
        String signature = sha1(str);

        // 5. 返回前端所需参数
        Map<String, String> result = new HashMap<>();
        result.put("appId", miniProgramAppId);
        result.put("timestamp", timestamp);
        result.put("nonceStr", noncestr);
        result.put("signature", signature);
        return result;
    }

    // SHA1加密工具方法
    private String sha1(String str) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            byte[] bytes = digest.digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}