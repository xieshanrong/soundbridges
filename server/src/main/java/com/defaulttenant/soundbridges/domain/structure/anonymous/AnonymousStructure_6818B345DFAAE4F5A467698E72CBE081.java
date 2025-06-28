package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgConfigEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081 {

    public GuaranteedDeliveryMsgConfigEntity guaranteedDeliveryMsgConfig;

    public GuaranteedDeliveryMsgConfigEntity getGuaranteedDeliveryMsgConfig() {
        return guaranteedDeliveryMsgConfig;
    } 

    public void setGuaranteedDeliveryMsgConfig(GuaranteedDeliveryMsgConfigEntity guaranteedDeliveryMsgConfig) {
        this.guaranteedDeliveryMsgConfig = guaranteedDeliveryMsgConfig; 
    } 

}
