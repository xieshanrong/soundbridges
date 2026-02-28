package com.defaulttenant.soundbridges.javalogic;
//TODO：可更新包名，生成源码时按包名路径存放

import org.springframework.stereotype.Service;
//TODO：可在此处引入通用的工具类
import callRelated.model.Entity.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

/**
* 扩展逻辑编写说明：
* 1、需要手动将包名.类名配置到扩展逻辑属性中；
* 2、@Service后不要有实例名称声明；
* 3、暂不支持三方jar包的使用。
*/
@Service
public class SendCardsService {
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
    public static final String SUCCESS_CODE = "00000";

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static final Logger log = LoggerFactory.getLogger("LCAP_EXTENSION_LOGGER");

    public void sendCards(String phone,String text) {
        String method = "1";
        String accessToken = getAccessToken(method);
        if (StringUtils.isEmpty(accessToken)){
            log.info("获取5g消息token为空");
            return;
        }
        String traceId = getTraceId();
        String timestamp = getTimestamp();

        String appid = "300017773098";
        String apid = "727220";
        String appkey = "90588991AE0B4F699932925F6664966C";
        String templateId = "688083c767770b41fa24e4f4";
        String messageChatbotURI = "sip:125200201211002393@botplatform.rcs.chinamobile.com";

        //组装请求头
        Map<String, String> headerMap = fiveMsgMap(traceId, timestamp,"outbound-blank-messaging-template",apid,appid);
        MessageEntity messageEntity = new MessageEntity();

        MessageOriginalData originalData = new MessageOriginalData();
        String destinationAddress = "tel:+86"+phone;

        try {
//            List<Suggestions> suggestionsList = getSuggestions(otherPh, traceId);
            List<Suggestions> suggestionsList =new ArrayList<>();
            //构建message
            ContentMessage message = getContentMessage(suggestionsList,"end");

            Contents contents = new Contents();
            contents.setMessage(message);
            String bodyTextJsonStr = MAPPER.writeValueAsString(contents);
            String bodyTextStr = "<![CDATA[" + bodyTextJsonStr + "]]>";

            ReqData reqData = new ReqData();
            reqData.setDestinationAddress(destinationAddress);
            reqData.setTemplateId(templateId);
            reqData.setContributionID(traceId);
            reqData.setConversationID(traceId);
            reqData.setBodyText(bodyTextStr);
            reqData.setShortMessageSupported(true);
            reqData.setMmsMessageSupported(false);
            reqData.setApplet2MessageSupported(false);
            reqData.setApplet2MessageFallbackAll(false);
            reqData.setStoreSupported(false);
            reqData.setSmsBodyText("【中移互联】[中移无障碍]您有一通新通话!您可以打开以下链接进入5G消息，畅享高效通话!https://hfx.net/i/oImmRe  SDATA[NoLink]");
            reqData.setH5BodyText(bodyTextStr);
//            reqData.setBodyTextContentType("multipart/mixed; boundary=\"next\"");
            reqData.setBodyTextContentType("application/vnd.gsma.botmessage.v1.0+json");
            reqData.setOuterNetMsgSupported(true);

            originalData.setAuthorization("Bearer "+accessToken);
            originalData.setServerRoot("https://rcs.10086.cn/5g-csp/csp-dev");
            originalData.setChatbotURI(messageChatbotURI);
            originalData.setReqData(reqData);

            String jsonStr = MAPPER.writeValueAsString(originalData);
            String sign = getSign(jsonStr, timestamp, traceId,appid,appkey);

            messageEntity.setSign(sign);
            messageEntity.setOriginalData(originalData);
            String body = MAPPER.writeValueAsString(messageEntity);
            //请求控制
            log.info("下发挂机卡片入参3：{}", body);
            log.info("下发挂机卡片请求头3：{}", headerMap);
            String newCallReqUrl = "http://10.19.219.11" + "/api/exec/msg/service";
            String videoRsp = postJson(newCallReqUrl, body, headerMap);
            log.info("下发挂机卡片返回3：{}", videoRsp);
        } catch (Exception e) {
            log.error("下发挂机卡片失败3：{}", e);
        }
    }

    private String getSign(String jsonString,String callTimestamp,
                           String traceId,String appid,String appkey){
        String s = String.join("", appid,appkey, traceId, callTimestamp,
                jsonString);
        log.info("签名加密前：{}", s);
        String signature = DigestUtils.md5Hex(s);
        log.info("签名加密后：{}", signature);
        return signature;
    }


    public String getAccessToken(String method) {
        String accessToken = null;
        String traceId = getTraceId();
        String timestamp = getTimestamp();
        Map<String, Object> originalData = new HashMap<>();
        Map<String, Object> data = new HashMap<>();
        data.put("originalData",originalData);

        String appid = "300017773098";
        String apid = "727220";
        String appkey = "90588991AE0B4F699932925F6664966C";

        //组装请求头
        Map<String, String> headerMap = fiveMsgMap(traceId, timestamp,"getAccessToken",apid,appid);

        try {
            String jsonStr = MAPPER.writeValueAsString(originalData);
            String sign = getSign(jsonStr, timestamp, traceId,appid,appkey);

            data.put("sign",sign);

            String body = MAPPER.writeValueAsString(data);

            //请求控制
            log.info("5g消息token入参：{}", body);
            log.info("5g消息token请求头：{}", headerMap);
            String newCallReqUrl = "http://10.19.219.11" + "/api/exec/msg/service";
            String tokenRsp = postJson(newCallReqUrl, body, headerMap);
            log.info("5g消息token返回：{}", tokenRsp);

            JSONObject jsonResponse = new JSONObject(tokenRsp);
            String resultCode = jsonResponse.optString("resultCode", "");
            if (SUCCESS_CODE.equals(resultCode)) {
                JSONObject rspData = jsonResponse.optJSONObject("rspData");
                if (rspData != null){
                    JSONObject dataRsp = rspData.optJSONObject("data");
                    if (dataRsp != null){
                        accessToken = dataRsp.optString("access_token", "");
                    }
                }
            }
        } catch (Exception e) {
            log.error("5g消息token异常：{}",e);
        }
        return accessToken;
    }

    private ContentMessage getContentMessage(List<Suggestions> suggestions,String type) {
        ContentMessage message = new ContentMessage();
        // 创建Media对象
        ContentMessage.Media media = new ContentMessage.Media();
        media.setMediaContentType("image/jpg");
        media.setMediaFileSize(5202);
            media.setThumbnailUrl("https://dev09-defaulttenant.cmic.site/upload/需求文档中4-1-通话结束后卡片消息提示.png?fileName=需求文档中4-1-通话结束后卡片消息提示.png&fut=1756802701072&ai=49dec575-07eb-485e-b6d7-daedce96cc1b&con=lcap_default_connection&fpp=/app");
            media.setMediaUrl("https://dev09-defaulttenant.cmic.site/upload/需求文档中4-1-通话结束后卡片消息提示.png?fileName=需求文档中4-1-通话结束后卡片消息提示.png&fut=1756802701072&ai=49dec575-07eb-485e-b6d7-daedce96cc1b&con=lcap_default_connection&fpp=/app");

        media.setThumbnailContentType("image/jpg");
        media.setThumbnailFileSize(1234);
        media.setHeight("MEDIUM_HEIGHT");

        // 创建Content对象
        ContentMessage.Content content = new ContentMessage.Content();
            content.setDescription("请求题。");
            content.setTitle("标题");
        content.setMedia(media);
//        content.setSuggestions(suggestions);

        // 创建Layout对象
        ContentMessage.Layout layout = new ContentMessage.Layout();
        layout.setCardOrientation("VERTICAL");
        layout.setCardWidth("MEDIUM_WIDTH");
        layout.setImageAlignment("LEFT");

        ContentMessage.GeneralPurposeCard generalPurposeCard = new ContentMessage.GeneralPurposeCard();
        generalPurposeCard.setContent(content);
        generalPurposeCard.setLayout(layout);

        message.setGeneralPurposeCard(generalPurposeCard);
        return message;
    }

    private Map<String, String> fiveMsgMap(String traceId, String timestamp,String apiCode,String apid,String appid) {
        Map<String, String> headerMap = new HashMap<>();
        headerMap.put("traceId", traceId);
        headerMap.put("timestamp", timestamp);
        headerMap.put("apId",apid);
        headerMap.put("appId",appid);
        headerMap.put("apiCode",apiCode);
        headerMap.put("apiVersion","1");
        return headerMap;
    }

    public static String postJson(String url, String jsonBody, Map<String, String> headers) throws IOException {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost httpPost = new HttpPost(url);
            httpPost.setEntity(new StringEntity(jsonBody, ContentType.APPLICATION_JSON));

            if (headers != null) {
                headers.forEach(httpPost::addHeader);
            }

            try (CloseableHttpResponse response = client.execute(httpPost)) {
                HttpEntity entity = response.getEntity();
                return entity != null ? EntityUtils.toString(entity, StandardCharsets.UTF_8) : null;
            }
        }
    }


    private String getTraceId(){
        // 生成随机的 UUID
        UUID uuid = UUID.randomUUID();
        String randomUUIDString = uuid.toString();

        String uuidWithoutHyphens = randomUUIDString.replaceAll("-", "");
        return uuidWithoutHyphens;
    }

    private String getTimestamp(){
        // 生成随机的 UUID
        Date now = new Date();

        // 定义时间格式
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");

        // 格式化当前时间
        String timestamp = formatter.format(now);
        return timestamp;
    }
}