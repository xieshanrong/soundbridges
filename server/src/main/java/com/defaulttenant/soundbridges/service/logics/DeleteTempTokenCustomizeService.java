package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.defaulttenant.soundbridges.repository.DeleteTempTokenCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesTempTokenEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DeleteTempTokenCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DeleteTempTokenCustomizeServiceMapper deleteTempTokenCustomizeServiceMapper;

    @Autowired
    private SoundBridgesTempTokenEntityService soundBridgesTempTokenEntityService;

    public void deleteTempToken() {
        ZonedDateTime expTime = ZonedDateTime.now();
        List<SoundBridgesTempTokenEntity> tokenList = new ArrayList<>();
        List<Long> idList = new ArrayList<>();
        expTime = Buildins.function().alterDateTime(Buildins.function().currDateTime("global"), "Increase", 2L, "day"); 
        tokenList = Buildins.function().listTransform(deleteTempTokenCustomizeServiceMapper.getAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(expTime), (item) -> item.soundBridgesTempToken); 
        if ((Buildins.function().length(tokenList).compareTo(0L) > 0)) {
            idList = Buildins.function().listTransform(tokenList, (item) -> item.id); 
            soundBridgesTempTokenEntityService.batchDelete(idList);
        } else {
        } 

        return ;
    } 

}
