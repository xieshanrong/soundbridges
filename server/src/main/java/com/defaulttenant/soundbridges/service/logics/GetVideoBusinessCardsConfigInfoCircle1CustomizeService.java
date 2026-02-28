package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.GetVideoBusinessCardsConfigInfoCircle1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetVideoBusinessCardsConfigInfoCircle1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetVideoBusinessCardsConfigInfoCircle1CustomizeServiceMapper getVideoBusinessCardsConfigInfoCircle1CustomizeServiceMapper;

    public Long getVideoBusinessCardsConfigInfoCircle1() {
        Long result = 0L;
        result = Buildins.function().length(Buildins.function().listTransform(getVideoBusinessCardsConfigInfoCircle1CustomizeServiceMapper.getAnonymousStructure_A6432BA4F0970C7F18C94E4D683AFD2B(), (item) -> item.videoBusinessCardsConfig)); 
        return result;
    } 

}
