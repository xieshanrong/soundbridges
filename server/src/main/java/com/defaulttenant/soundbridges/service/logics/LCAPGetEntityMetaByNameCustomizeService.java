package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.domain.entities.LCAPEntityMeta; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.repository.LCAPGetEntityMetaByNameCustomizeServiceMapper; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPGetEntityMetaByNameCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetEntityMetaByNameCustomizeServiceMapper lCAPGetEntityMetaByNameCustomizeServiceMapper;

    public LCAPEntityMeta lCAPGetEntityMetaByName(String name) {
        List<AnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC> search = new ArrayList<>();
        LCAPEntityMeta result = new LCAPEntityMeta();
        if (CommonFunctionUtil.hasValue(name)) {
            search = lCAPGetEntityMetaByNameCustomizeServiceMapper.getAnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC(name); 
            if (CommonFunctionUtil.hasValue(search)) {
                result = CommonFunctionUtil.listHead(search).lCAPEntityMeta; 
            } else {
                result = CommonFunctionUtil.New(LCAPEntityMeta.class); 
            } 

        } else {
            result = CommonFunctionUtil.New(LCAPEntityMeta.class); 
        } 

        return result;
    } 

}
