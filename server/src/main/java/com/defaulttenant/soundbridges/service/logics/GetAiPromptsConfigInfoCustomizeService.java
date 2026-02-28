package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A274036F51034D33F58D463A2F5815E2; 
import com.defaulttenant.soundbridges.repository.GetAiPromptsConfigInfoCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetAiPromptsConfigInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetAiPromptsConfigInfoCustomizeServiceMapper getAiPromptsConfigInfoCustomizeServiceMapper;

    public AnonymousStructure_A274036F51034D33F58D463A2F5815E2 getAiPromptsConfigInfo() {
        List<AnonymousStructure_A274036F51034D33F58D463A2F5815E2> list = new ArrayList<>();
        Long num = 0L;
        AnonymousStructure_A274036F51034D33F58D463A2F5815E2 result = new AnonymousStructure_A274036F51034D33F58D463A2F5815E2();
        list = Buildins.function().listTransform(getAiPromptsConfigInfoCustomizeServiceMapper.getAnonymousStructure_C31A9D702AC22418E0FA29F34CA80D6B(), (item) -> item.aiPromptsConfig); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            num = Buildins.function().randomInt(0L, (Buildins.function().length(list) - 1L)); 
            result = Buildins.function().get(list, num); 
        } else {
        } 

        return result;
    } 

}
