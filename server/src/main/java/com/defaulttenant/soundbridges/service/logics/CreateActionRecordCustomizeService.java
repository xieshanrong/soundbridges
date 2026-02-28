package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesActionRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.ActionRecordParamStructure; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesActionRecordsEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateActionRecordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SoundBridgesActionRecordsEntityService soundBridgesActionRecordsEntityService;

    public void createActionRecord(ActionRecordParamStructure Param) {
        SoundBridgesActionRecordsEntity addActionRecords = new SoundBridgesActionRecordsEntity();
        addActionRecords.logContent = Param.logContent; 
        addActionRecords.userId = Param.userId; 
        addActionRecords.type = Param.type; 

        Param.logContent = Param.logContent; 
        if (Buildins.function().hasValue(addActionRecords.userId)) {
            addActionRecords.userId = GlobalContext.getSessionVariable().currentUser.userId; 
        } else {
        } 

        soundBridgesActionRecordsEntityService.create(addActionRecords);
        return ;
    } 

}
