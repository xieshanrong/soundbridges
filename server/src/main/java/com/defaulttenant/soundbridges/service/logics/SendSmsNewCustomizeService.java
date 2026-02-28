package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi.CommonMarketBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi.SendMailNewStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.ConvertJsonToXmlService; 
import com.defaulttenant.soundbridges.javalogic.GenerateSmsSignService; 
import com.defaulttenant.soundbridges.javalogic.SendXmlPostService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class SendSmsNewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GenerateSmsSignService generateSmsSignService;

    @Autowired
    private ConvertJsonToXmlService convertJsonToXmlService;

    @Autowired
    private SendXmlPostService sendXmlPostService;

    @Resource
    private AppAddrProperties appAddr;

    public void sendSmsNew(String code, String goodsName, String ph) {
        String mapStr = "";
        String sign = "";
        String rsp = "";
        Long templateId = 0L;
        Long yiwangTemplateId = 0L;
        CommonMarketBodyStructure body = new CommonMarketBodyStructure();
        SendMailNewStructure sendmailnew = new SendMailNewStructure();
        String timestamp = "";
        String appkey = "";
        String appsecret = "";
        Long appfrom = 0L;
        String expiredTime = "";
        Long pph = 0L;
        Long spnumber = 0L;
        String xmlStr = "";
        String xml = "";
        Boolean variable1 = false;
        String userid = "";
        String result = "";
        String url = "";
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        templateId = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("smsTemplateId"), Long.class); 
        yiwangTemplateId = Buildins.function().fromString(naslConfigurationComponent.getCustomConfig("smsyiwangTemplateId"), Long.class); 
        timestamp = new StringBuilder().append(Buildins.function().toString(Buildins.function().formatDateTime(Buildins.function().currDateTime("global"), "yyyy-MM-dd HH:mm:ss", "global"))).toString(); 
        appkey = naslConfigurationComponent.getCustomConfig("smsAppKey"); 
        appsecret = naslConfigurationComponent.getCustomConfig("smsAppSecret"); 
        appfrom = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("smsAppFrom"), Long.class); 
        spnumber = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("smsspnumber"), Long.class); 
        expiredTime = new StringBuilder().append(Buildins.function().toString(Buildins.function().formatDateTime(Buildins.function().alterDateTime(Buildins.function().currDateTime("global"), "Increase", 10L, "minute"), "yyyy-MM-dd HH:mm:ss", "global"))).toString(); 
        pph = Buildins.function().convert(ph, Long.class); 
        sendmailnew.timestamp = timestamp; 
        sendmailnew.app_key = appkey; 
        sendmailnew.app_secret = appsecret; 
        sendmailnew.app_from = appfrom; 
        sendmailnew.receiver_mail = pph; 
        sendmailnew.spnumber = spnumber; 
        sendmailnew.serviceType = "SMS"; 
        sendmailnew.onlySendType = 0L; 
        sendmailnew.expiredTime = expiredTime; 
        sendmailnew.templateType = 1L; 
        sendmailnew.templateVar = new StringBuilder().append(Buildins.function().toString(code)).append(Buildins.function().toString(",")).append(Buildins.function().toString(goodsName)).toString(); 
        sendmailnew.yiwangTemplateVar = new StringBuilder().append(Buildins.function().toString(code)).toString(); 
        sendmailnew.yiwangTemplateType = 1L; 
        sendmailnew.templateId = templateId; 
        sendmailnew.yiwangTemplateId = yiwangTemplateId; 

        mapStr = JacksonUtils.toJson(sendmailnew); 
        sign = generateSmsSignService.generateSmsSign(mapStr); 
        sendmailnew.sign_code = sign; 
        body.sendmail = sendmailnew; 
        xmlStr = JacksonUtils.toJson(sendmailnew); 
        xml = convertJsonToXmlService.convertJsonToXml(xmlStr); 
        url = naslConfigurationComponent.getCustomConfig("smsCenterApiUrl"); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("下发短信，用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，入参：")).append(Buildins.function().toString(xml)).append(Buildins.function().toString("，请求url为：")).append(Buildins.function().toString(url)).toString()));
        result = sendXmlPostService.sendXmlPost(url, xml); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("下发短信，用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，返回：")).append(Buildins.function().toString(result)).toString()));
        if (variable1) {
            rsp = ClientContext.get("HTTP").call(new HttpCallRequest<Object, String>().setUrl(appAddr.getAddr().getOrDefault("smscenterapi", "") + "/SendMailModule/commonIndustry").setOpenSsl(appAddr.getAddr().get("smscenterapi-OpenSSL")).addHeader("Content-Type", "application/xml").setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(String.class)).getResult(); 
        } else {
        } 

        return ;
    } 

}
