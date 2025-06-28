package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.example.lcbIpUtil.model.VO.IpModel; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesActionRecordsEntity; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.example.lcbIpUtil.api.LoginInfoUtil; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesActionRecordsEntityService; 
import com.defaulttenant.soundbridges.domain.structure.ActionRecordParamStructure; 

@Service
public class CreateActionRecordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoginInfoUtil loginInfoUtil;

    @Autowired
    private SoundBridgesActionRecordsEntityService soundBridgesActionRecordsEntityService;

    public void createActionRecord(ActionRecordParamStructure Param) {
        SoundBridgesActionRecordsEntity addActionRecords = new SoundBridgesActionRecordsEntity();
        IpModel ipInfo = new IpModel();
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("createActionRecord入参：")).append(CommonFunctionUtil.toString(Param)).toString()));
        ipInfo = loginInfoUtil.ipModel(); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("操作日志ipInfo是什么：")).append(CommonFunctionUtil.toString(ipInfo)).toString()));
        addActionRecords.address = (ipInfo.subdivision + (" " + ipInfo.city)); 
        addActionRecords.ip = ipInfo.ip; 
        addActionRecords.displayName = Param.displayName; 
        addActionRecords.userId = Param.userId; 
        addActionRecords.type = Param.type; 

        soundBridgesActionRecordsEntityService.create(addActionRecords);
        return ;
    } 

}
