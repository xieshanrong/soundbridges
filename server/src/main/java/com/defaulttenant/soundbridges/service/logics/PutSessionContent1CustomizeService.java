package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SessionContentEntity; 
import com.defaulttenant.soundbridges.service.entities.SessionContentEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.Arrays; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class PutSessionContent1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SessionContentEntityService sessionContentEntityService;

    public void putSessionContent1(SessionContentEntity param1) {
        if (((Buildins.function().notEquals(null, param1)) && (Buildins.function().notEquals(null, param1.id)))) {
            sessionContentEntityService.update(param1, Arrays.asList("id", "audioUUid", "content"));
        } else {
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("putSessionContent1  参数为空  ：")).append(Buildins.function().toString(param1)).toString()));
        } 

        return ;
    } 

}
