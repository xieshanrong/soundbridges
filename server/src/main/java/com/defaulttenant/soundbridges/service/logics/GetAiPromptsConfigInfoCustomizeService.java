package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.repository.GetAiPromptsConfigInfoCustomizeServiceMapper; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.domain.entities.AiPromptsConfigEntity; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetAiPromptsConfigInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetAiPromptsConfigInfoCustomizeServiceMapper getAiPromptsConfigInfoCustomizeServiceMapper;

    public AiPromptsConfigEntity getAiPromptsConfigInfo() {
        List<AiPromptsConfigEntity> list = new ArrayList<>();
        Long num = 0L;
        AiPromptsConfigEntity result = new AiPromptsConfigEntity();
        list = CommonFunctionUtil.listTransform(getAiPromptsConfigInfoCustomizeServiceMapper.getAnonymousStructure_F266A02EACAFC35A228C50BBC26D4086(), (item) -> item.aiPromptsConfig); 
        if ((CommonFunctionUtil.length(list).compareTo(0L) > 0)) {
            num = CommonFunctionUtil.randomInt(0L, (CommonFunctionUtil.length(list) - 1L)); 
            result = CommonFunctionUtil.get(list, num); 
        } else {
        } 

        return result;
    } 

}
