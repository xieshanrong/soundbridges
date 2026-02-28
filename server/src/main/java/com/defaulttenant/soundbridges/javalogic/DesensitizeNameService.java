package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class DesensitizeNameService {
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
    /**
     * 姓名脱敏方法
     * @param name 原始姓名
     * @return 脱敏后的姓名
     */
    public  String desensitizeName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return name;
        }

        name = name.trim();
        int length = name.length();

        if (length == 1) {
            // 单字名，直接返回
            return name;
        } else if (length == 2) {
            return name.charAt(0) + "*";
        } else {
            StringBuilder result = new StringBuilder();
            result.append(name.charAt(0)); // 添加第一个字
            // 添加中间部分的*
            for (int i = 0; i < length - 2; i++) {
                result.append("*");
            }
            // 添加最后一个字
            result.append(name.charAt(length - 1));
            return result.toString();
        }
    }
}