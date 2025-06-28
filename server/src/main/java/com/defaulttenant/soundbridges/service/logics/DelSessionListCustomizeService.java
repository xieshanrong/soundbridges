package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.repository.DelSessionListCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7758404A978E8009067789E39F1B8AD3; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.service.entities.SessionContentAIEntityService; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class DelSessionListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DelSessionListCustomizeServiceMapper delSessionListCustomizeServiceMapper;

    @Autowired
    private SessionContentAIEntityService sessionContentAIEntityService;

    public Boolean delSessionList(String userid) {
        List<AnonymousStructure_7758404A978E8009067789E39F1B8AD3> list = new ArrayList<>();
        Boolean result = false;
        list = delSessionListCustomizeServiceMapper.getAnonymousStructure_7758404A978E8009067789E39F1B8AD3(userid); 
        if (CommonFunctionUtil.hasValue(CommonFunctionUtil.length(list))) {
            sessionContentAIEntityService.batchDelete(CommonFunctionUtil.listTransform(list, (item) -> item.sessionContentAI.id));
        } else {
        } 

        result = true; 
        return result;
    } 

}
