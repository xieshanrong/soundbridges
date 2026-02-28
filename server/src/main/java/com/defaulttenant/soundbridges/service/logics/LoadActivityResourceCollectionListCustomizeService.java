package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3; 
import com.defaulttenant.soundbridges.repository.LoadActivityResourceCollectionListCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadActivityResourceCollectionListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadActivityResourceCollectionListCustomizeServiceMapper loadActivityResourceCollectionListCustomizeServiceMapper;

    public List<AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3> loadActivityResourceCollectionList() {
        List<AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3> result = new ArrayList<>();
        result = loadActivityResourceCollectionListCustomizeServiceMapper.getAnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3(); 
        return result;
    } 

}
