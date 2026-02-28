package com.defaulttenant.soundbridges.service.logics; 

import com.cola.custSpeechTranscription.api.CustConApi; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ClearMesCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CustConApi custConApi;

    public void clearMes() {
        String userid = "";
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        custConApi.clearUserMessages(userid);
        return ;
    } 

}
