package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.repository.LCAPGetLogicMetaByNameCustomizeServiceMapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F596B746DC08704D55A3AF5333D966BF; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPLogicMeta; 

@Service
public class LCAPGetLogicMetaByNameCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetLogicMetaByNameCustomizeServiceMapper lCAPGetLogicMetaByNameCustomizeServiceMapper;

    public LCAPLogicMeta lCAPGetLogicMetaByName(String name) {
        List<AnonymousStructure_F596B746DC08704D55A3AF5333D966BF> search = new ArrayList<>();
        LCAPLogicMeta result = new LCAPLogicMeta();
        if (CommonFunctionUtil.hasValue(name)) {
            search = lCAPGetLogicMetaByNameCustomizeServiceMapper.getAnonymousStructure_F596B746DC08704D55A3AF5333D966BF(name); 
            if (CommonFunctionUtil.hasValue(search)) {
                result = CommonFunctionUtil.listHead(search).lCAPLogicMeta; 
            } else {
                result = CommonFunctionUtil.New(LCAPLogicMeta.class); 
            } 

        } else {
            result = CommonFunctionUtil.New(LCAPLogicMeta.class); 
        } 

        return result;
    } 

}
