package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7188CC245FCEE7C7F246998FA253C2D2 {

    public AnonymousStructure_F37680FD6B0716657AAC67620202E3B3 guaranteedDeliveryMsgSetting;

    public AnonymousStructure_F37680FD6B0716657AAC67620202E3B3 getGuaranteedDeliveryMsgSetting() {
        return guaranteedDeliveryMsgSetting;
    } 

    public void setGuaranteedDeliveryMsgSetting(AnonymousStructure_F37680FD6B0716657AAC67620202E3B3 guaranteedDeliveryMsgSetting) {
        this.guaranteedDeliveryMsgSetting = guaranteedDeliveryMsgSetting; 
    } 

}
