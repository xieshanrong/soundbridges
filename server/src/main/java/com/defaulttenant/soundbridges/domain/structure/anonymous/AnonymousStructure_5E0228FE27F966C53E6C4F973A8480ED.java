package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.RegistrationEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED {

    public RegistrationEntity registration;

    public RegistrationEntity getRegistration() {
        return registration;
    } 

    public void setRegistration(RegistrationEntity registration) {
        this.registration = registration; 
    } 

}
