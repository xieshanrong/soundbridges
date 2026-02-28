package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SessionContentAIEntity; 
import com.defaulttenant.soundbridges.domain.structure.CreateSessionContentAIDataStructure; 
import com.defaulttenant.soundbridges.service.entities.SessionContentAIEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateSessionContentAICustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SessionContentAIEntityService sessionContentAIEntityService;

    public CreateSessionContentAIDataStructure createSessionContentAI(SessionContentAIEntity param2) {
        LambdaParamWrapper<SessionContentAIEntity> variable1 = new LambdaParamWrapper<>(new SessionContentAIEntity());
        CreateSessionContentAIDataStructure result = new CreateSessionContentAIDataStructure();
        param2.userId = GlobalContext.getSessionVariable().currentUser.userId; 
        variable1.param = sessionContentAIEntityService.create(param2); 
        result = Buildins.function().newWithInitiation(new CreateSessionContentAIDataStructure(), _bean1 -> {
    _bean1.content = variable1.param.content; 
    _bean1.type = variable1.param.type; 
    _bean1.mediaUrl = variable1.param.mediaUrl; 
    _bean1.isUser = variable1.param.isUser; 
    _bean1.duration = variable1.param.duration; 
    _bean1.size = variable1.param.size; 
    _bean1.guide = variable1.param.guide; 
    _bean1.answer = variable1.param.answer; 
    _bean1.id = variable1.param.id; 
    _bean1.isGuiding = variable1.param.isGuiding; 
} ); 
        return result;
    } 

}
