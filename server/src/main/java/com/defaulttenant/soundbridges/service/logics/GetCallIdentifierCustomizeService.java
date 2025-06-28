package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.repository.GetCallIdentifierCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_58DA9706F91775903B6422D7209DA239; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetCallIdentifierCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCallIdentifierCustomizeServiceMapper getCallIdentifierCustomizeServiceMapper;

    public AnonymousStructure_58DA9706F91775903B6422D7209DA239 getCallIdentifier(String callIdentifier) {
        List<AnonymousStructure_58DA9706F91775903B6422D7209DA239> rsp = new ArrayList<>();
        AnonymousStructure_58DA9706F91775903B6422D7209DA239 result = new AnonymousStructure_58DA9706F91775903B6422D7209DA239();
        rsp = getCallIdentifierCustomizeServiceMapper.getAnonymousStructure_58DA9706F91775903B6422D7209DA239(callIdentifier); 
        if ((CommonFunctionUtil.length(rsp).compareTo(0L) > 0)) {
            result = CommonFunctionUtil.listHead(rsp); 
        } else {
        } 

        return result;
    } 

}
