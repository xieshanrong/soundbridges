package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081; 
import com.defaulttenant.soundbridges.repository.GetTemplateContentByCurTempalteIdCustomizeServiceMapper; 

@Service
public class GetTemplateContentByCurTempalteIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTemplateContentByCurTempalteIdCustomizeServiceMapper getTemplateContentByCurTempalteIdCustomizeServiceMapper;

    public String getTemplateContentByCurTempalteId(String curTempalteId) {
        List<AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081> variable1 = new ArrayList<>();
        String result = "";
        variable1 = getTemplateContentByCurTempalteIdCustomizeServiceMapper.getAnonymousStructure_6818B345DFAAE4F5A467698E72CBE081(curTempalteId); 
        if (CommonFunctionUtil.hasValue(variable1)) {
            result = CommonFunctionUtil.listHead(variable1).guaranteedDeliveryMsgConfig.templateContent; 
        } else {
        } 

        return result;
    } 

}
