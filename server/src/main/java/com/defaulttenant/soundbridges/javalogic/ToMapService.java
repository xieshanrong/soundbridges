package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.*;
/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class ToMapService {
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
    public Map<String, Object> toMap(String str) {
        //TODO：此处可编写自定义Java代码
        Map<String, Object> result1 = convertJsonToMap(str);
        return result1;
    }


    public static Map<String, Object> convertJsonToMap(String jsonStr) {
        try {
            ObjectMapper mapper = new ObjectMapper();

            // 1. 将JSON字符串解析为List<Map>
            List<Map<String, Object>> dataList = mapper.readValue(
                    jsonStr,
                    new TypeReference<List<Map<String, Object>>>() {}
            );

            // 2. 按照sortOrder排序
            dataList.sort(Comparator.comparingInt(item -> (Integer) item.get("sortOrder")));

            // 3. 创建结果Map
            Map<String, Object> result = new LinkedHashMap<>();
            List<Map<String, String>> childList = new ArrayList<>();

            // 临时变量用于存储二级标题和内容
            String currentSecondaryTitle = "";
            boolean hasSecondaryTitle = false;

            // 4. 遍历处理数据
            for (Map<String, Object> item : dataList) {
                String taskCode = (String) item.get("taskCode");
                String taskText = (String) item.get("taskText");

                switch (taskCode) {
                    case "firstLevelTitle":
                        result.put("firstLevelTitle", taskText);
                        break;
                    case "firstLevelSubtitle":
                        result.put("firstLevelSubtitle", taskText);
                        break;
                    case "secondaryTitle":
                        // 如果是新的secondaryTitle，保存到临时变量
                        currentSecondaryTitle = taskText;
                        hasSecondaryTitle = true;
                        break;
                    case "secondaryContent":
                        // 创建child对象
                        Map<String, String> child = new LinkedHashMap<>();
                        child.put("secondaryTitle", hasSecondaryTitle ? currentSecondaryTitle : "");
                        child.put("secondaryContent", taskText);
                        childList.add(child);
                        // 重置临时变量
                        currentSecondaryTitle = "";
                        hasSecondaryTitle = false;
                        break;
                }
            }

            // 5. 如果有孤立的secondaryTitle（没有对应的secondaryContent），添加到childList
            if (hasSecondaryTitle && !currentSecondaryTitle.isEmpty()) {
                Map<String, String> child = new LinkedHashMap<>();
                child.put("secondaryTitle", currentSecondaryTitle);
                child.put("secondaryContent", "");
                childList.add(child);
            }

//            // 6. 将childList放入结果Map，如果没有child数据则添加一个空对象
//            if (childList.isEmpty()) {
//                Map<String, String> emptyChild = new LinkedHashMap<>();
//                emptyChild.put("secondaryTitle", "");
//                emptyChild.put("secondaryContent", "");
//                childList.add(emptyChild);
//            }
            result.put("child", childList);

            return result;

        } catch (Exception e) {
            // 发生异常时返回一个包含默认结构的Map
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("firstLevelTitle", "");
            result.put("firstLevelSubtitle", "");

            List<Map<String, String>> childList = new ArrayList<>();
            Map<String, String> emptyChild = new LinkedHashMap<>();
            emptyChild.put("secondaryTitle", "");
            emptyChild.put("secondaryContent", "");
            childList.add(emptyChild);
            result.put("child", childList);

            return result;
        }
    }
}