package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0B6EF741C69C361A98B0FDC0887D0973 {

    public AnonymousStructure_72B8E5F6F7962AF671DD1BCBD2398C13 guaranteedDeliveryMsgConfig;

    public AnonymousStructure_72B8E5F6F7962AF671DD1BCBD2398C13 getGuaranteedDeliveryMsgConfig() {
        return guaranteedDeliveryMsgConfig;
    } 

    public void setGuaranteedDeliveryMsgConfig(AnonymousStructure_72B8E5F6F7962AF671DD1BCBD2398C13 guaranteedDeliveryMsgConfig) {
        this.guaranteedDeliveryMsgConfig = guaranteedDeliveryMsgConfig; 
    } 

}
