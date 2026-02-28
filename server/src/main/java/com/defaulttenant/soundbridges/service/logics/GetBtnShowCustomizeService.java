package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.BtnShowEnumEnum; 
import com.defaulttenant.soundbridges.repository.GetBtnShowCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetBtnShowCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetBtnShowCustomizeServiceMapper getBtnShowCustomizeServiceMapper;

    public BtnShowEnumEnum getBtnShow() {
        BtnShowEnumEnum result = null;
        result = Buildins.function().listHead(getBtnShowCustomizeServiceMapper.getAnonymousStructure_265FF8617D01A8EAE4AB5E682E3AFB48()).agreement.btnVideoOrAudio; 
        return result;
    } 

}
