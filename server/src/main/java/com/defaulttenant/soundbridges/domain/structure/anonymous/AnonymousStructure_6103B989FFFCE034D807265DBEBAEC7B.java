package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B {

    public AnonymousStructure_7E0E322B075EBC3764C23D4820BD5BF0 guaranteedDeliveryMsgConfig;

    public AnonymousStructure_7E0E322B075EBC3764C23D4820BD5BF0 getGuaranteedDeliveryMsgConfig() {
        return guaranteedDeliveryMsgConfig;
    } 

    public void setGuaranteedDeliveryMsgConfig(AnonymousStructure_7E0E322B075EBC3764C23D4820BD5BF0 guaranteedDeliveryMsgConfig) {
        this.guaranteedDeliveryMsgConfig = guaranteedDeliveryMsgConfig; 
    } 

}
