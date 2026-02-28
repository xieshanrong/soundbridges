package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1731A0137CA703EE30B3EBDBDA0E0A19; 
import com.defaulttenant.soundbridges.repository.DelSessionListCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SessionContentAIEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelSessionListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DelSessionListCustomizeServiceMapper delSessionListCustomizeServiceMapper;

    @Autowired
    private SessionContentAIEntityService sessionContentAIEntityService;

    public Boolean delSessionList(String userid) {
        List<AnonymousStructure_1731A0137CA703EE30B3EBDBDA0E0A19> list = new ArrayList<>();
        Boolean result = false;
        list = delSessionListCustomizeServiceMapper.getAnonymousStructure_1731A0137CA703EE30B3EBDBDA0E0A19(userid); 
        if (Buildins.function().hasValue(Buildins.function().length(list))) {
            sessionContentAIEntityService.batchDelete(Buildins.function().listTransform(list, (item) -> item.sessionContentAI.id));
        } else {
        } 

        result = true; 
        return result;
    } 

}
