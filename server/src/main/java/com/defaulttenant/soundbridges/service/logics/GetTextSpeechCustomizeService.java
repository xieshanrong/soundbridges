package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287; 
import com.defaulttenant.soundbridges.repository.GetTextSpeechCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetTextSpeechCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTextSpeechCustomizeServiceMapper getTextSpeechCustomizeServiceMapper;

    public AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287 getTextSpeech(String uuid, String state) {
        List<AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287> rsp = new ArrayList<>();
        AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287 result = new AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287();
        if (Buildins.function().hasValue(uuid)) {
            rsp = getTextSpeechCustomizeServiceMapper.getAnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287(uuid); 
            if ((Buildins.function().length(rsp).compareTo(0L) > 0)) {
                result = Buildins.function().listHead(rsp); 
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
