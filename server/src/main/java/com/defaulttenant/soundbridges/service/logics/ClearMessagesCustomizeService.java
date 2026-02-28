package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.example.demo.cust.ChatConApi; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ClearMessagesCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ChatConApi chatConApi;

    public void clearMessages() {
        String userid = "";
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        if (Buildins.function().hasValue(userid)) {
            chatConApi.clearUserMessages(userid);
        } else {
        } 

        return ;
    } 

}
