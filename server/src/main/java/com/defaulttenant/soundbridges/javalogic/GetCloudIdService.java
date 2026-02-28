package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Random;
import org.springframework.beans.factory.annotation.Value;

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class GetCloudIdService {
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
    @Value("${custom.cloudDiskAppid}")
    private String appId;

    public String getCloudId() {
        //TODO：此处可编写自定义Java代码
        // 1. 生成时间戳部分
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
        // 2. 生成3位随机数（包含前导零）
        int randomNum = new Random().nextInt(1000); // 0-999
        // 格式化为固定三位数（不足三位前面补零）
        String threeDigitRandom = String.format("%03d", randomNum);
        // 3. 拼接原始字符串
        String rawString = appId + "_" + timestamp + threeDigitRandom;
        // 4. Base64编码并转换
        String uuid = Base64.getEncoder().encodeToString(rawString.getBytes());
        return uuid;
    }
}