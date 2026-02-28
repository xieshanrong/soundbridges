package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.javalogic.TimestampValidService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetTimeVerificationCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private TimestampValidService timestampValidService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    public Boolean getTimeVerification(String timeStr) {
        Boolean result = false;
        if (Buildins.function().hasValue(timeStr)) {
            result = timestampValidService.timestampValid(timeStr, naslConfigurationComponent.getCustomConfig("qrCodeDuration")); 
        } else {
            result = false; 
        } 

        return result;
    } 

}
