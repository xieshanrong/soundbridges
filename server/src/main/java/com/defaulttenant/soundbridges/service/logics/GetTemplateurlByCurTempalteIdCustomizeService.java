package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_41E12317B9A3FCF32310C95F53CCD59F; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_837EA50927838D51F141F2946B57332B; 
import com.defaulttenant.soundbridges.repository.GetTemplateurlByCurTempalteIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetTemplateurlByCurTempalteIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTemplateurlByCurTempalteIdCustomizeServiceMapper getTemplateurlByCurTempalteIdCustomizeServiceMapper;

    public AnonymousStructure_41E12317B9A3FCF32310C95F53CCD59F getTemplateurlByCurTempalteId(String curTempalteId) {
        List<AnonymousStructure_837EA50927838D51F141F2946B57332B> variable1 = new ArrayList<>();
        AnonymousStructure_41E12317B9A3FCF32310C95F53CCD59F result = new AnonymousStructure_41E12317B9A3FCF32310C95F53CCD59F();
        variable1 = getTemplateurlByCurTempalteIdCustomizeServiceMapper.getAnonymousStructure_837EA50927838D51F141F2946B57332B(curTempalteId); 
        if (Buildins.function().hasValue(variable1)) {
            result = Buildins.function().listHead(variable1).videoBusinessCardsConfig; 
        } else {
        } 

        return result;
    } 

}
