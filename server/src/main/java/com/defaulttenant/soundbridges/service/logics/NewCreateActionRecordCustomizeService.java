package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesActionRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.ActionRecordParamStructure; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesActionRecordsEntityService; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class NewCreateActionRecordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SoundBridgesActionRecordsEntityService soundBridgesActionRecordsEntityService;

    public void newCreateActionRecord(ActionRecordParamStructure Param) {
        SoundBridgesActionRecordsEntity addActionRecords = new SoundBridgesActionRecordsEntity();
        addActionRecords.logContent = Param.logContent; 
        addActionRecords.userId = Param.userId; 
        addActionRecords.type = Param.type; 

        soundBridgesActionRecordsEntityService.create(addActionRecords);
        return ;
    } 

}
