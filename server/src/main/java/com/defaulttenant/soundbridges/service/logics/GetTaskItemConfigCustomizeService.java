package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9; 
import com.defaulttenant.soundbridges.repository.GetTaskItemConfigCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetTaskItemConfigCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTaskItemConfigCustomizeServiceMapper getTaskItemConfigCustomizeServiceMapper;

    public List<AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9> getTaskItemConfig(Long activityId) {
        List<AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9> list = new ArrayList<>();
        List<AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9> result = new ArrayList<>();
        list = getTaskItemConfigCustomizeServiceMapper.getSql1(activityId); 
        result = list; 
        return result;
    } 

}
