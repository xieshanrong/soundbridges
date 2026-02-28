package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5917950B63CF550B97A772B20BC20041; 
import com.defaulttenant.soundbridges.repository.GetSmsTemplateListCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetSmsTemplateListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetSmsTemplateListCustomizeServiceMapper getSmsTemplateListCustomizeServiceMapper;

    public List<AnonymousStructure_5917950B63CF550B97A772B20BC20041> getSmsTemplateList() {
        List<AnonymousStructure_5917950B63CF550B97A772B20BC20041> result = new ArrayList<>();
        result = getSmsTemplateListCustomizeServiceMapper.getAnonymousStructure_5917950B63CF550B97A772B20BC20041(); 
        return result;
    } 

}
