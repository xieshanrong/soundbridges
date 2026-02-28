package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_64CD902E9A6CAD31D35082EEFF199B53; 
import com.defaulttenant.soundbridges.repository.GetCateList1CustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCateList1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCateList1CustomizeServiceMapper getCateList1CustomizeServiceMapper;

    public List<AnonymousStructure_64CD902E9A6CAD31D35082EEFF199B53> getCateList1() {
        List<AnonymousStructure_64CD902E9A6CAD31D35082EEFF199B53> result = new ArrayList<>();
        result = getCateList1CustomizeServiceMapper.getAnonymousStructure_64CD902E9A6CAD31D35082EEFF199B53(); 
        return result;
    } 

}
