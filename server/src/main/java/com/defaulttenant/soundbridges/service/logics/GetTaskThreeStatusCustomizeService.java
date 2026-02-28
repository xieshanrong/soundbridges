package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77E5BF03CF062C986222B812C7895F06; 
import com.defaulttenant.soundbridges.repository.GetTaskThreeStatusCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetTaskThreeStatusCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTaskThreeStatusCustomizeServiceMapper getTaskThreeStatusCustomizeServiceMapper;

    public AnonymousStructure_77E5BF03CF062C986222B812C7895F06 getTaskThreeStatus() {
        String userid = "";
        AnonymousStructure_77E5BF03CF062C986222B812C7895F06 rsp = new AnonymousStructure_77E5BF03CF062C986222B812C7895F06();
        AnonymousStructure_77E5BF03CF062C986222B812C7895F06 result = new AnonymousStructure_77E5BF03CF062C986222B812C7895F06();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        rsp = getTaskThreeStatusCustomizeServiceMapper.getSql1(userid); 
        result = rsp; 
        return result;
    } 

}
