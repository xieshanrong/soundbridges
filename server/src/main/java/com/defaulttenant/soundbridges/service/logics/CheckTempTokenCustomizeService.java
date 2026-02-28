package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.defaulttenant.soundbridges.repository.CheckTempTokenCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CheckTempTokenCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CheckTempTokenCustomizeServiceMapper checkTempTokenCustomizeServiceMapper;

    public Boolean checkTempToken(String userId, String token) {
        List<SoundBridgesTempTokenEntity> tempTokenList = new ArrayList<>();
        Boolean result = false;
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("checkTempToken入参,userId:")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(", token:")).append(Buildins.function().toString(token)).toString()));
        tempTokenList = Buildins.function().listTransform(checkTempTokenCustomizeServiceMapper.getAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(userId, token), (item) -> item.soundBridgesTempToken); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("checkTempToken入参,tempTokenList:")).append(Buildins.function().toString(tempTokenList)).toString()));
        if ((Buildins.function().hasValue(tempTokenList) && (Buildins.function().length(tempTokenList).compareTo(0L) > 0))) {
            result = true; 
        } else {
        } 

        return result;
    } 

}
