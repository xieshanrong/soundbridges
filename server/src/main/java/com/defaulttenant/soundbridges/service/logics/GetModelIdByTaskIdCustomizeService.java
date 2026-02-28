package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6951ABF9297B16DD39569792BBDC5721; 
import com.defaulttenant.soundbridges.repository.GetModelIdByTaskIdCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetModelIdByTaskIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetModelIdByTaskIdCustomizeServiceMapper getModelIdByTaskIdCustomizeServiceMapper;

    public List<AnonymousStructure_6951ABF9297B16DD39569792BBDC5721> getModelIdByTaskId(String taskId) {
        List<AnonymousStructure_6951ABF9297B16DD39569792BBDC5721> result = new ArrayList<>();
        result = getModelIdByTaskIdCustomizeServiceMapper.getAnonymousStructure_6951ABF9297B16DD39569792BBDC5721(taskId); 
        return result;
    } 

}
