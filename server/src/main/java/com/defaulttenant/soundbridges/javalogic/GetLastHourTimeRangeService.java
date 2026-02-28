package com.defaulttenant.soundbridges.javalogic;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime; // 保留原入参类型不变
import java.time.ZonedDateTime; // 新增：导入平台传参的类型
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Service
public class GetLastHourTimeRangeService {

    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 核心方法：保留LocalDateTime入参，内部手动转换平台传入的ZonedDateTime
     * @param currentDateTime 无时区时间对象
     * @return Map集合，封装业务所需时间
     */
    public Map<String, String> getLastHourTimeRange(ZonedDateTime zonedDateTime) {
        Map<String, String> timeRangeMap = new HashMap<>(2);
        if (zonedDateTime == null) {
            timeRangeMap.put("qryBeginDateTime", "");
            timeRangeMap.put("qryEndDateTime", "");
            return timeRangeMap;
        }
        
        // ============ 核心转换代码：一行完成 ZonedDateTime → LocalDateTime ============
        LocalDateTime currentDateTime = zonedDateTime.toLocalDateTime();
        
        // ============ 核心计算逻辑，完全不变 ============
        LocalDateTime beginDateTime = currentDateTime.minusHours(1).withMinute(0).withSecond(0);
        LocalDateTime endDateTime = beginDateTime.withMinute(59).withSecond(59);

        timeRangeMap.put("qryBeginDateTime", DATETIME_FORMATTER.format(beginDateTime));
        timeRangeMap.put("qryEndDateTime", DATETIME_FORMATTER.format(endDateTime));
        return timeRangeMap;
    }
}