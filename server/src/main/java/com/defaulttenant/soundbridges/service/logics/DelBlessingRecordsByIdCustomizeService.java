package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.service.entities.BlessingRecordsEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelBlessingRecordsByIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private BlessingRecordsEntityService blessingRecordsEntityService;

    public void delBlessingRecordsById(Long brId) {
        if (Buildins.function().hasValue(brId)) {
            blessingRecordsEntityService.delete(brId);
        } else {
        } 

        return ;
    } 

}
