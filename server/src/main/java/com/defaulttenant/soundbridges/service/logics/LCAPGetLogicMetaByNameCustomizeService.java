package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPLogicMeta; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45; 
import com.defaulttenant.soundbridges.repository.LCAPGetLogicMetaByNameCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetLogicMetaByNameCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetLogicMetaByNameCustomizeServiceMapper lCAPGetLogicMetaByNameCustomizeServiceMapper;

    public LCAPLogicMeta lCAPGetLogicMetaByName(String name) {
        List<AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45> search = new ArrayList<>();
        LCAPLogicMeta result = new LCAPLogicMeta();
        if (Buildins.function().hasValue(name)) {
            search = lCAPGetLogicMetaByNameCustomizeServiceMapper.getAnonymousStructure_AE56CB94A33179D0A9EED126A5544B45(name); 
            if (Buildins.function().hasValue(search)) {
                result = Buildins.function().listHead(search).lCAPLogicMeta; 
            } else {
                result = Buildins.function().New(LCAPLogicMeta.class); 
            } 

        } else {
            result = Buildins.function().New(LCAPLogicMeta.class); 
        } 

        return result;
    } 

}
