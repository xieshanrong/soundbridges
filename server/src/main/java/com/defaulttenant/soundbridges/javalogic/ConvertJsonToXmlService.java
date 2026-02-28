package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.StringWriter;
/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class ConvertJsonToXmlService {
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
    public String convertJsonToXml(String jsonStr){
        try{
        JSONObject json = new JSONObject(jsonStr);

        // 创建XML文档
        DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
        Document doc = docBuilder.newDocument();

        // 创建根元素
        Element rootElement = doc.createElement("sendmail");
        doc.appendChild(rootElement);

        // 按顺序添加元素
        String[] elementOrder = {
                "timestamp", "app_key", "app_secret", "sign_code", "app_from",
                "receiver_mail", "title", "spnumber", "serviceType", "extend",
                "businessId", "uuid", "msgfmt", "msglevel", "msgreceipt",
                "mmsId", "onlySendType", "pushUrlMark", "passThroughMsg",
                "expiredTime", "templateType", "templateId", "templateVar",
                "yiwangTemplateType", "yiwangTemplateId", "yiwangTemplateVar"
        };

//        // 添加示例中存在的但JSON中没有的元素
//        String[] extraElements = {
//                "endTaskId", "processMode", "businessTaskId", "taskNumbers"
//        };

        for (String elementName : elementOrder) {
            Element element = doc.createElement(elementName);
            if (json.has(elementName)) {
                Object value = json.get(elementName);
                if (value != null && !value.toString().equals("null")) {
                    element.setTextContent(value.toString());
                }
            }
            rootElement.appendChild(element);
        }

        // 添加额外的空元素
//        for (String elementName : extraElements) {
//            Element element = doc.createElement(elementName);
//            rootElement.appendChild(element);
//        }

        // 转换为XML字符串
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        transformer.setOutputProperty(javax.xml.transform.OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty(javax.xml.transform.OutputKeys.INDENT, "yes");

        StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(doc), new StreamResult(writer));

        return writer.toString();
        }catch (Exception e){
            
        }
        return null;
    }
}