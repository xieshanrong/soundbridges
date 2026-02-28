package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SmsVerificationEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_EDC539E60D8D63E067FE428947E2C700 {

    public SmsVerificationEntity smsVerification;

    public SmsVerificationEntity getSmsVerification() {
        return smsVerification;
    } 

    public void setSmsVerification(SmsVerificationEntity smsVerification) {
        this.smsVerification = smsVerification; 
    } 

}
