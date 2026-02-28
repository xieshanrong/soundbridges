package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgSettingEntity; 
import com.defaulttenant.soundbridges.domain.structure.GuaranteedDeliveryMsgSettingDataStructure; 
import com.defaulttenant.soundbridges.service.entities.GuaranteedDeliveryMsgSettingEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateOrUpdateGuaranteedDeliveryMsgSettingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GuaranteedDeliveryMsgSettingEntityService guaranteedDeliveryMsgSettingEntityService;

    public void createOrUpdateGuaranteedDeliveryMsgSetting(GuaranteedDeliveryMsgSettingDataStructure GuaranteedDeliveryMsgSettingData) {
        LambdaParamWrapper<GuaranteedDeliveryMsgSettingDataStructure> GuaranteedDeliveryMsgSettingDataWrapper = new LambdaParamWrapper<>(GuaranteedDeliveryMsgSettingData);
        GuaranteedDeliveryMsgSettingEntity GuaranteedDeliveryMsgSetting = new GuaranteedDeliveryMsgSettingEntity();
        GuaranteedDeliveryMsgSetting = Buildins.function().newWithInitiation(new GuaranteedDeliveryMsgSettingEntity(), _bean1 -> {
    _bean1.templateId = GuaranteedDeliveryMsgSettingDataWrapper.param.templateId; 
    _bean1.phone = GuaranteedDeliveryMsgSettingDataWrapper.param.phone; 
    _bean1.phoneStr = GuaranteedDeliveryMsgSettingDataWrapper.param.phoneStr; 
    _bean1.userId = GuaranteedDeliveryMsgSettingDataWrapper.param.userId; 
    _bean1.displayName = GuaranteedDeliveryMsgSettingDataWrapper.param.displayName; 
    _bean1.id = GuaranteedDeliveryMsgSettingDataWrapper.param.id; 
} ); 
        guaranteedDeliveryMsgSettingEntityService.createOrUpdate(GuaranteedDeliveryMsgSetting, null);
        return ;
    } 

}
