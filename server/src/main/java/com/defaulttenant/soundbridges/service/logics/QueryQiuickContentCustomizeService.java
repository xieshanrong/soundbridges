package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3; 
import com.defaulttenant.soundbridges.repository.QueryQiuickContentCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class QueryQiuickContentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private QueryQiuickContentCustomizeServiceMapper queryQiuickContentCustomizeServiceMapper;

    public List<AnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3> queryQiuickContent(Long cateId) {
        List<AnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3> result = new ArrayList<>();
        result = queryQiuickContentCustomizeServiceMapper.getAnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3(cateId, GlobalContext.getSessionVariable().currentUser); 
        return result;
    } 

}
