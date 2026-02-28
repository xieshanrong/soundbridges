package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_106DC1985BE85178366F7823C3B7C7A5; 
import com.defaulttenant.soundbridges.repository.GetTemplateContentByCurTempalteIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetTemplateContentByCurTempalteIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTemplateContentByCurTempalteIdCustomizeServiceMapper getTemplateContentByCurTempalteIdCustomizeServiceMapper;

    public String getTemplateContentByCurTempalteId(String curTempalteId) {
        List<AnonymousStructure_106DC1985BE85178366F7823C3B7C7A5> variable1 = new ArrayList<>();
        String result = "";
        variable1 = getTemplateContentByCurTempalteIdCustomizeServiceMapper.getAnonymousStructure_106DC1985BE85178366F7823C3B7C7A5(curTempalteId); 
        if (Buildins.function().hasValue(variable1)) {
            result = Buildins.function().listHead(variable1).guaranteedDeliveryMsgConfig.templateContent; 
        } else {
        } 

        return result;
    } 

}
