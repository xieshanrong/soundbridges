package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.XML;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class DowloadStrService {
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
    public String dowloadStr(String xmlStr,Boolean isArray) {
           try {
            JSONObject jsonObject = XML.toJSONObject(xmlStr);
            JSONObject result = jsonObject.getJSONObject("result");
            log.info("gws-dowloadStr-result:{}" + result);
             int resultCode = result.getInt("resultCode");
              String stringValue = result.getString("String");
            if (0!=resultCode) {
                        log.info("gws-dowloadStr-进来错误1-start");
                // 获取错误描述信息
                String desc = result.getString("desc");
                // 构建错误信息的 JSON 对象
                JSONObject errorResult = new JSONObject();
                errorResult.put("resultCode", resultCode);
                errorResult.put("desc", desc);
                JSONObject errorJson = new JSONObject();
                errorJson.put("result", errorResult);
                log.info("gws-dowloadStr-进来错误1-errorJson{}",errorJson);
                return errorJson.toString();
            }
            if (!isArray){
                                        log.info("gws-dowloadStr-进来错误2-start");

                JSONObject notArrayJson = new JSONObject();
                notArrayJson.put("resultCode", resultCode);
                notArrayJson.put("url", stringValue);
                JSONObject notArrayResultJson = new JSONObject();
                notArrayResultJson.put("result", notArrayJson);
                String s = notArrayResultJson.toString();
                                                        log.info("gws-dowloadStr-进来错误2-{}",s);
                return s;
            }
            String[] itemArray = stringValue.split("</?item>");
                        log.info("gws-dowloadStr-itemArray:{}",itemArray);

            JSONArray stringArray = new JSONArray();
            for (String item : itemArray) {
                if (item.trim().isEmpty()) {
                    continue;
                }
                String[] parts = item.split("\\|", 2);
                if (parts.length == 2) {
                    String contentID = parts[0].trim();
                    String downloadURL = parts[1].trim();
                    JSONObject itemObj = new JSONObject();
                    itemObj.put("contentID", contentID);
                    itemObj.put("downloadURL", downloadURL);
                    stringArray.put(itemObj);
                }
            }
            log.info("gws-dowloadStr-stringArray:{}",stringArray);

            // 重新设置 String 字段为 JSON 数组
            result.put("String", stringArray);
          String resultStr=  jsonObject.toString();
           log.info("gws-dowloadStr-resultStr:{}",resultStr);

            return resultStr;
        } catch (Exception e) {
            log.error("gws-dowloadStr-Exception:{}",e);
        }
        return null;
    }
}