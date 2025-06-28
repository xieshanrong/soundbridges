package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgSettingEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5448A1BEFEF4345473EBD825020840F9 {

    public GuaranteedDeliveryMsgSettingEntity guaranteedDeliveryMsgSetting;

    public GuaranteedDeliveryMsgSettingEntity getGuaranteedDeliveryMsgSetting() {
        return guaranteedDeliveryMsgSetting;
    } 

    public void setGuaranteedDeliveryMsgSetting(GuaranteedDeliveryMsgSettingEntity guaranteedDeliveryMsgSetting) {
        this.guaranteedDeliveryMsgSetting = guaranteedDeliveryMsgSetting; 
    } 

}
