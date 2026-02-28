package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719; 
import com.defaulttenant.soundbridges.repository.GetCateList2CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCateList2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCateList2CustomizeServiceMapper getCateList2CustomizeServiceMapper;

    public List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> getCateList2(String name) {
        List<AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719> result = new ArrayList<>();
        if (Buildins.function().hasValue(name)) {
            result = getCateList2CustomizeServiceMapper.getAnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719(name, GlobalContext.getSessionVariable().currentUser); 
        } else {
        } 

        return result;
    } 

}
