package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8354C550D133094CD0DB290C29839B09; 
import com.defaulttenant.soundbridges.repository.GetActivityResourceAllocationListCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetActivityResourceAllocationListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetActivityResourceAllocationListCustomizeServiceMapper getActivityResourceAllocationListCustomizeServiceMapper;

    public List<AnonymousStructure_8354C550D133094CD0DB290C29839B09> getActivityResourceAllocationList() {
        List<AnonymousStructure_8354C550D133094CD0DB290C29839B09> result = new ArrayList<>();
        result = getActivityResourceAllocationListCustomizeServiceMapper.getAnonymousStructure_8354C550D133094CD0DB290C29839B09(); 
        return result;
    } 

}
