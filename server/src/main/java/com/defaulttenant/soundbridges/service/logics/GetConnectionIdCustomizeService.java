package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.example.demo.cust.ChatConApi; 
import com.example.demo.cust.MessageRsp; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetConnectionIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ChatConApi chatConApi;

    public MessageRsp getConnectionId() {
        String userid = "";
        MessageRsp rsp = new MessageRsp();
        MessageRsp result = new MessageRsp();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        if (Buildins.function().hasValue(userid)) {
            rsp = chatConApi.getShareInfo(userid); 
            result = rsp; 
        } else {
        } 

        return result;
    } 

}
