package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SessionContentEntity; 
import com.defaulttenant.soundbridges.domain.structure.CreateSessionContentDataStructure; 
import com.defaulttenant.soundbridges.service.entities.SessionContentEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.Arrays; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class PutSessionContentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SessionContentEntityService sessionContentEntityService;

    public SessionContentEntity putSessionContent(CreateSessionContentDataStructure param1) {
        LambdaParamWrapper<CreateSessionContentDataStructure> param1Wrapper = new LambdaParamWrapper<>(param1);
        LambdaParamWrapper<SessionContentEntity> variable1 = new LambdaParamWrapper<>(new SessionContentEntity());
        SessionContentEntity result = new SessionContentEntity();
        variable1.param = sessionContentEntityService.update(Buildins.function().newWithInitiation(new SessionContentEntity(), _bean1 -> {
    _bean1.content = param1Wrapper.param.content; 
    _bean1.mediaUrl = param1Wrapper.param.mediaUrl; 
    _bean1.id = param1Wrapper.param.id; 
} ), Arrays.asList("id", "audioUUid", "content")); 
        result = Buildins.function().newWithInitiation(new SessionContentEntity(), _bean1 -> {
    _bean1.content = variable1.param.content; 
    _bean1.type = variable1.param.type; 
    _bean1.id = variable1.param.id; 
    _bean1.audioUUid = variable1.param.audioUUid; 
} ); 
        return result;
    } 

}
