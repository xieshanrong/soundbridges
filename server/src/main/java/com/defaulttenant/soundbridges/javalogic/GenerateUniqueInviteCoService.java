package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
import java.security.SecureRandom;
// import java.time.LocalDateTime;
// import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.UUID;
//TODO：可在此处引入通用的工具类

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class GenerateUniqueInviteCoService {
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

    // 定义邀请码字符集（移除易混淆的 0/O 1/l）
    private static final String BASE_CHARACTERS = "23456789ABCDEFGHJKLMNPQRSTUVWXYZ";
    private static final Random RANDOM = new SecureRandom(); // 安全随机数生成器
    
    public String generateUniqueInviteCode() {
        //TODO：此处可编写自定义Java代码

        // if (lengthNum <= 0 || lengthNum > 32) {
        //     lengthNum = 8;
        // }
        
        // 生成UUID并转换为无符号字符串
        String uuid = UUID.randomUUID().toString().replace("-", "").toUpperCase();
        // 截取前length位 + 随机字符补充（确保长度和随机性）
        StringBuilder sb = new StringBuilder(uuid.substring(0, Math.min(8, 16)));
        
        // 如果长度不足，补充随机字符
        while (sb.length() < 8) {
            sb.append(BASE_CHARACTERS.charAt(RANDOM.nextInt(BASE_CHARACTERS.length())));
        }
        
        return sb.toString();
    }
}