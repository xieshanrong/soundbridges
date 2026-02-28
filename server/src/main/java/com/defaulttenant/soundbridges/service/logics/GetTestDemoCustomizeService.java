package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.javalogic.VerifySm2Service; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetTestDemoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private VerifySm2Service verifySm2Service;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    public void getTestDemo(String param1) {
        String variable1 = "";
        variable1 = verifySm2Service.verifySm2(naslConfigurationComponent.getCustomConfig("verifyPublicKey"), param1); 
        return ;
    } 

}
