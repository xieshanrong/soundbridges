package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QrCodeShareEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.DisconnectEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ExpiredEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ShareEnumEnum; 
import com.defaulttenant.soundbridges.service.entities.QrCodeShareEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.Arrays; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class TestDemoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private QrCodeShareEntityService qrCodeShareEntityService;

    public void testDemo(Long param2) {
        QrCodeShareEntity variable1 = new QrCodeShareEntity();
        QrCodeShareEntity param1 = new QrCodeShareEntity();
        param1 = qrCodeShareEntityService.get(param2); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("原始数据是什么：")).append(Buildins.function().toString(param1)).toString()));
        param1.isShare = ShareEnumEnum.FIELD_1; 
        param1.isDisconnect = DisconnectEnumEnum.FIELD_1; 
        param1.isEexpired = ExpiredEnumEnum.FIELD_1; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("修改之后的数据是什么：")).append(Buildins.function().toString(param1)).toString()));
        variable1 = qrCodeShareEntityService.update(param1, Arrays.asList("id", "isShare", "isDisconnect", "isEexpired")); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("执行完语句之后是什么：")).append(Buildins.function().toString(variable1)).toString()));
        return ;
    } 

}
