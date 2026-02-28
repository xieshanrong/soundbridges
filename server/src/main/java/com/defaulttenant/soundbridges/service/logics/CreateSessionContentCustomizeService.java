package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SessionContentEntity; 
import com.defaulttenant.soundbridges.domain.structure.CreateSessionContentDataStructure; 
import com.defaulttenant.soundbridges.service.entities.SessionContentEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateSessionContentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SessionContentEntityService sessionContentEntityService;

    public CreateSessionContentDataStructure createSessionContent(SessionContentEntity param1) {
        LambdaParamWrapper<SessionContentEntity> variable1 = new LambdaParamWrapper<>(new SessionContentEntity());
        CreateSessionContentDataStructure result = new CreateSessionContentDataStructure();
        param1.userId = GlobalContext.getSessionVariable().currentUser.userId; 
        variable1.param = sessionContentEntityService.create(param1); 
        result = Buildins.function().newWithInitiation(new CreateSessionContentDataStructure(), _bean1 -> {
    _bean1.id = variable1.param.id; 
    _bean1.content = variable1.param.content; 
    _bean1.type = variable1.param.type; 
    _bean1.mediaUrl = variable1.param.mediaUrl; 
    _bean1.isUser = variable1.param.isUser; 
    _bean1.duration = variable1.param.duration; 
    _bean1.editedText = variable1.param.editedText; 
    _bean1.size = variable1.param.size; 
    _bean1.title = variable1.param.title; 
    _bean1.audioUUid = variable1.param.audioUUid; 
    _bean1.operationType = variable1.param.operationType; 
} ); 
        return result;
    } 

}
