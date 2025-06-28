package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.repository.GetTemplateurlByCurTempalteIdCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetTemplateurlByCurTempalteIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTemplateurlByCurTempalteIdCustomizeServiceMapper getTemplateurlByCurTempalteIdCustomizeServiceMapper;

    public String getTemplateurlByCurTempalteId(String curTempalteId) {
        List<AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE> variable1 = new ArrayList<>();
        String result = "";
        variable1 = getTemplateurlByCurTempalteIdCustomizeServiceMapper.getAnonymousStructure_30DC60AF19FD05A52A3719624899EAFE(curTempalteId); 
        if (CommonFunctionUtil.hasValue(variable1)) {
            result = CommonFunctionUtil.listHead(variable1).videoBusinessCardsConfig.templateUrl; 
        } else {
        } 

        return result;
    } 

}
