package com.defaulttenant.soundbridges.service.logics; 

import com.cola.custSpeechTranscription.cust.CustChatConApi; 
import com.cola.custSpeechTranscription.cust.CustMessageRequest; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ConvertToTextCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CustChatConApi custChatConApi;

    public void convertToText(String text) {
        String userid = "";
        CustMessageRequest body = new CustMessageRequest();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("convertToText的userid为：")).append(Buildins.function().toString(userid)).toString()));
        body.userId = userid; 
        body.messageStr = text; 

        custChatConApi.sendSayMessage(body);
        return ;
    } 

}
