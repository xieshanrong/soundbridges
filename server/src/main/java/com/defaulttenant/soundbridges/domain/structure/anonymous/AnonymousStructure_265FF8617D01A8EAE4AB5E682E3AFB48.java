package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_265FF8617D01A8EAE4AB5E682E3AFB48 {

    public AnonymousStructure_57CBBA35A4D38579A06EA690DC9F3565 agreement;

    public AnonymousStructure_57CBBA35A4D38579A06EA690DC9F3565 getAgreement() {
        return agreement;
    } 

    public void setAgreement(AnonymousStructure_57CBBA35A4D38579A06EA690DC9F3565 agreement) {
        this.agreement = agreement; 
    } 

}
