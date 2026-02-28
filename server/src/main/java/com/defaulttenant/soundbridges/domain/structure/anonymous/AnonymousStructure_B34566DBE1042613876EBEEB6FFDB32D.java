package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.CallPhoneEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D {

    public CallPhoneEntity callPhone;

    public CallPhoneEntity getCallPhone() {
        return callPhone;
    } 

    public void setCallPhone(CallPhoneEntity callPhone) {
        this.callPhone = callPhone; 
    } 

}
