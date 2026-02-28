package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_55622F03DF643B39E1BD78BE941CBBC9 {

    public AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA guaranteedDeliveryMsgSetting;

    public AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA getGuaranteedDeliveryMsgSetting() {
        return guaranteedDeliveryMsgSetting;
    } 

    public void setGuaranteedDeliveryMsgSetting(AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA guaranteedDeliveryMsgSetting) {
        this.guaranteedDeliveryMsgSetting = guaranteedDeliveryMsgSetting; 
    } 

}
