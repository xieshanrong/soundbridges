package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_106DC1985BE85178366F7823C3B7C7A5 {

    public GuaranteedDeliveryMsgConfigEntity guaranteedDeliveryMsgConfig;

    public GuaranteedDeliveryMsgConfigEntity getGuaranteedDeliveryMsgConfig() {
        return guaranteedDeliveryMsgConfig;
    } 

    public void setGuaranteedDeliveryMsgConfig(GuaranteedDeliveryMsgConfigEntity guaranteedDeliveryMsgConfig) {
        this.guaranteedDeliveryMsgConfig = guaranteedDeliveryMsgConfig; 
    } 

}
