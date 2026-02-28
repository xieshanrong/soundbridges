package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
//TODO：可在此处引入通用的工具类

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class TimestampValidService  {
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
    public boolean timestampValid(String timestamp, String duration) {
        try {
            // 处理空参数情况
            if (timestamp == null || duration == null) {
                return false;
            }

            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            Date timestampDate = formatter.parse(timestamp);
            Date now = new Date();

            // 计算时间差（毫秒）
            long timeDiff = now.getTime() - timestampDate.getTime();
            // 处理duration转换，避免空指针和类型冲突
            long durationMillis = TimeUnit.MINUTES.toMillis(Long.parseLong(duration));

            // 验证时间差是否在有效范围内（非负且不超过有效时长）
            return timeDiff >= 0 && timeDiff <= durationMillis;
        } catch (Exception e) {
            // 解析异常或其他错误时返回无效
            return false;
        }
    }
}