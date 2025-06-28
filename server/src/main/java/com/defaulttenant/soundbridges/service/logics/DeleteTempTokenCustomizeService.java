package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import java.util.ArrayList; 
import java.time.ZonedDateTime; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesTempTokenEntityService; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.repository.DeleteTempTokenCustomizeServiceMapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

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
        expTime = CommonFunctionUtil.alterDateTime(CommonFunctionUtil.currDateTime("global"), "Increase", 2L, "day"); 
        tokenList = CommonFunctionUtil.listTransform(deleteTempTokenCustomizeServiceMapper.getAnonymousStructure_E96EECB10B514D150294F34FC129101C(expTime), (item) -> item.soundBridgesTempToken); 
        if ((CommonFunctionUtil.length(tokenList).compareTo(0L) > 0)) {
            idList = CommonFunctionUtil.listTransform(tokenList, (item) -> item.id); 
            soundBridgesTempTokenEntityService.batchDelete(idList);
        } else {
        } 

        return ;
    } 

}
