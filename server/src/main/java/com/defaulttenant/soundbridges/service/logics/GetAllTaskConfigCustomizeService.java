package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9; 
import com.defaulttenant.soundbridges.repository.GetAllTaskConfigCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetAllTaskConfigCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetAllTaskConfigCustomizeServiceMapper getAllTaskConfigCustomizeServiceMapper;

    public List<AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9> getAllTaskConfig() {
        List<AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9> list = new ArrayList<>();
        List<AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9> result = new ArrayList<>();
        list = Buildins.function().listTransform(getAllTaskConfigCustomizeServiceMapper.getAnonymousStructure_A5625FFAFC9D66D8DF865E3CC21C1CEA(), (item) -> item.soundTaskConfig); 
        result = list; 
        return result;
    } 

}
