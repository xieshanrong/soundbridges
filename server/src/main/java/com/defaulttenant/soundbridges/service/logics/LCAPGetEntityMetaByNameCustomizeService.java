package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPEntityMeta; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0695500381F1AB551742491037C6E904; 
import com.defaulttenant.soundbridges.repository.LCAPGetEntityMetaByNameCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetEntityMetaByNameCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetEntityMetaByNameCustomizeServiceMapper lCAPGetEntityMetaByNameCustomizeServiceMapper;

    public LCAPEntityMeta lCAPGetEntityMetaByName(String name) {
        List<AnonymousStructure_0695500381F1AB551742491037C6E904> search = new ArrayList<>();
        LCAPEntityMeta result = new LCAPEntityMeta();
        if (Buildins.function().hasValue(name)) {
            search = lCAPGetEntityMetaByNameCustomizeServiceMapper.getAnonymousStructure_0695500381F1AB551742491037C6E904(name); 
            if (Buildins.function().hasValue(search)) {
                result = Buildins.function().listHead(search).lCAPEntityMeta; 
            } else {
                result = Buildins.function().New(LCAPEntityMeta.class); 
            } 

        } else {
            result = Buildins.function().New(LCAPEntityMeta.class); 
        } 

        return result;
    } 

}
