package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CallRecordsEntity; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.service.entities.CallRecordsEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateCallRecordsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private CallRecordsEntityService callRecordsEntityService;

    public void createCallRecords(CallRecordsEntity dto) {
        if (Buildins.function().hasValue(dto.numA)) {
            dto.numA = aesEncService.aesEnc(dto.numA); 
        } else {
        } 

        if (Buildins.function().hasValue(dto.numX)) {
            dto.numX = aesEncService.aesEnc(dto.numX); 
        } else {
        } 

        dto.numB = aesEncService.aesEnc(dto.numB); 
        callRecordsEntityService.createOrUpdate(dto, null);
        return ;
    } 

}
