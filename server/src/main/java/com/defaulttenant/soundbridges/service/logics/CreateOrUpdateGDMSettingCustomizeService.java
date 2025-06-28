package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.service.entities.GuaranteedDeliveryMsgSettingEntityService; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import java.util.Arrays; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgSettingEntity; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class CreateOrUpdateGDMSettingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GuaranteedDeliveryMsgSettingEntityService guaranteedDeliveryMsgSettingEntityService;

    @Autowired
    private AesDecService aesDecService;

    public GuaranteedDeliveryMsgSettingEntity createOrUpdateGDMSetting(GuaranteedDeliveryMsgSettingEntity settingParam) {
        String phoneStr = "";
        GuaranteedDeliveryMsgSettingEntity result = new GuaranteedDeliveryMsgSettingEntity();
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用createOrUpdateGDMSetting入参：")).append(CommonFunctionUtil.toString(settingParam)).toString()));
        if (CommonFunctionUtil.hasValue(settingParam.id)) {
            result = guaranteedDeliveryMsgSettingEntityService.update(settingParam, Arrays.asList("id", "templateId", "updatedTime", "updatedBy")); 
        } else {
            phoneStr = aesDecService.aesDec(CommonFunctionUtil.mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "Phone")); 
            settingParam.displayName = CommonFunctionUtil.mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "DisplayName"); 
            settingParam.phoneStr = new StringBuilder().append(CommonFunctionUtil.toString(CommonFunctionUtil.subString(phoneStr, 0L, 3L))).append(CommonFunctionUtil.toString("****")).append(CommonFunctionUtil.toString(CommonFunctionUtil.subString(phoneStr, 7L, 4L))).toString(); 
            settingParam.userId = GlobalContext.getSessionVariable().currentUser.userId; 
            settingParam.phone = CommonFunctionUtil.mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "Phone"); 

            result = guaranteedDeliveryMsgSettingEntityService.create(settingParam); 
        } 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用createOrUpdateGDMSetting回参：")).append(CommonFunctionUtil.toString(result)).toString()));
        return result;
    } 

}
