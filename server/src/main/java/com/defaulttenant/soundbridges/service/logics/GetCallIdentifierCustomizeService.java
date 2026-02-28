package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5; 
import com.defaulttenant.soundbridges.repository.GetCallIdentifierCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCallIdentifierCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCallIdentifierCustomizeServiceMapper getCallIdentifierCustomizeServiceMapper;

    public AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5 getCallIdentifier(String callIdentifier) {
        List<AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5> rsp = new ArrayList<>();
        AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5 result = new AnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5();
        rsp = getCallIdentifierCustomizeServiceMapper.getAnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5(callIdentifier); 
        if ((Buildins.function().length(rsp).compareTo(0L) > 0)) {
            result = Buildins.function().listHead(rsp); 
        } else {
        } 

        return result;
    } 

}
