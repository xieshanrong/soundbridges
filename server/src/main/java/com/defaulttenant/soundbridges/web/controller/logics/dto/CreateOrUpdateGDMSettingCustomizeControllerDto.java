package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgSettingEntity; 

public class CreateOrUpdateGDMSettingCustomizeControllerDto {

    public GuaranteedDeliveryMsgSettingEntity settingParam;

    public GuaranteedDeliveryMsgSettingEntity getSettingParam() {
        return settingParam;
    } 

    public void setSettingParam(GuaranteedDeliveryMsgSettingEntity settingParam) {
        this.settingParam = settingParam; 
    } 

}
