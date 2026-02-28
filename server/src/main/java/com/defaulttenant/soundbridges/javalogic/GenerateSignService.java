package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类
import cn.hutool.crypto.digest.DigestAlgorithm;
import cn.hutool.crypto.digest.Digester;
import org.springframework.beans.factory.annotation.Value;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class GenerateSignService {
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

    @Value("${custom.trainingPlatformAppId}")
    private String trainingPlatformAppId;

    @Value("${custom.trainingPlatformAppKey}")
    private String trainingPlatformAppKey;

    public String generateSign( String seq, String timeStamp, String cmdType, String body) {
        // 按照规则拼接字符串: appId+seq+timeStamp+cmdType+body+appKey
        StringBuilder sb = new StringBuilder();
        sb.append(trainingPlatformAppId);
        sb.append(seq);
        sb.append(timeStamp);
        sb.append(cmdType);
        sb.append(body);
        sb.append(trainingPlatformAppKey);

        // 使用SHA256算法生成签名
        Digester digester = new Digester(DigestAlgorithm.SHA256);
        String sign = digester.digestHex(sb.toString());

        log.info("生成签名，原文: {}，签名: {}", sb.toString(), sign);
        return sign;
    }
}