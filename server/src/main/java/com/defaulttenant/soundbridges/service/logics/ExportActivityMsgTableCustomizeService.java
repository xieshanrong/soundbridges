package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.UserActivityFilterStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.ExportActivityMsgTableCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ExportActivityMsgTableCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private ExportActivityMsgTableCustomizeServiceMapper exportActivityMsgTableCustomizeServiceMapper;

    public List<AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D> exportActivityMsgTable(UserActivityFilterStructure filter) {
        List<AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D> list = new ArrayList<>();
        if (Buildins.function().hasValue(filter.phone)) {
            filter.phone = aesEncService.aesEnc(filter.phone); 
        } else {
            LCAP_LOGGER.info(Buildins.function().toString("手机号码空"));
        } 

        if (Buildins.function().hasValue(filter.userName)) {
            filter.userName = aesEncService.aesEnc(filter.userName); 
        } else {
            LCAP_LOGGER.info(Buildins.function().toString("手机号码空"));
        } 

        if (Buildins.function().hasValue(filter.userNumber)) {
            filter.userNumber = aesEncService.aesEnc(filter.userNumber); 
        } else {
            LCAP_LOGGER.info(Buildins.function().toString("手机号码空"));
        } 

        list = exportActivityMsgTableCustomizeServiceMapper.getSql1(filter); 
        return list;
    } 

}
