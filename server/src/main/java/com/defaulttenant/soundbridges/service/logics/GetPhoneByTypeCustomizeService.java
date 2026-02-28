package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.CallPhoneTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D; 
import com.defaulttenant.soundbridges.repository.GetPhoneByTypeCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetPhoneByTypeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetPhoneByTypeCustomizeServiceMapper getPhoneByTypeCustomizeServiceMapper;

    public String getPhoneByType(CallPhoneTypeEnum type) {
        List<AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D> variable1 = new ArrayList<>();
        String result = "";
        variable1 = getPhoneByTypeCustomizeServiceMapper.getAnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D(type); 
        if (Buildins.function().hasValue(variable1)) {
            result = Buildins.function().listHead(variable1).callPhone.phone; 
        } else {
        } 

        return result;
    } 

}
