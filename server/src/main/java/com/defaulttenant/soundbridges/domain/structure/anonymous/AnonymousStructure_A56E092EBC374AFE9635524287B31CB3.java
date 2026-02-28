package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A56E092EBC374AFE9635524287B31CB3 {

    public AnonymousStructure_788CFA4D3D58118DA16F58D44EE1F56D registration;

    public AnonymousStructure_788CFA4D3D58118DA16F58D44EE1F56D getRegistration() {
        return registration;
    } 

    public void setRegistration(AnonymousStructure_788CFA4D3D58118DA16F58D44EE1F56D registration) {
        this.registration = registration; 
    } 

}
