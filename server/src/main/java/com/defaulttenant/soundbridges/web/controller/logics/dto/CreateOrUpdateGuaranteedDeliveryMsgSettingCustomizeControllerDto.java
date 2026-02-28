package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.structure.GuaranteedDeliveryMsgSettingDataStructure; 

public class CreateOrUpdateGuaranteedDeliveryMsgSettingCustomizeControllerDto {

    public GuaranteedDeliveryMsgSettingDataStructure GuaranteedDeliveryMsgSettingData;

    public GuaranteedDeliveryMsgSettingDataStructure getGuaranteedDeliveryMsgSettingData() {
        return GuaranteedDeliveryMsgSettingData;
    } 

    public void setGuaranteedDeliveryMsgSettingData(GuaranteedDeliveryMsgSettingDataStructure GuaranteedDeliveryMsgSettingData) {
        this.GuaranteedDeliveryMsgSettingData = GuaranteedDeliveryMsgSettingData; 
    } 

}
