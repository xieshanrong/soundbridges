package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1CEBCAE36A07E8DDEE68BD27AE78B2A8; 
import com.defaulttenant.soundbridges.repository.GetVideoBusinessCardsConfigInfoCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetVideoBusinessCardsConfigInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetVideoBusinessCardsConfigInfoCustomizeServiceMapper getVideoBusinessCardsConfigInfoCustomizeServiceMapper;

    public List<AnonymousStructure_1CEBCAE36A07E8DDEE68BD27AE78B2A8> getVideoBusinessCardsConfigInfo() {
        List<AnonymousStructure_1CEBCAE36A07E8DDEE68BD27AE78B2A8> result = new ArrayList<>();
        result = Buildins.function().listTransform(getVideoBusinessCardsConfigInfoCustomizeServiceMapper.getAnonymousStructure_A6432BA4F0970C7F18C94E4D683AFD2B(), (item) -> item.videoBusinessCardsConfig); 
        return result;
    } 

}
