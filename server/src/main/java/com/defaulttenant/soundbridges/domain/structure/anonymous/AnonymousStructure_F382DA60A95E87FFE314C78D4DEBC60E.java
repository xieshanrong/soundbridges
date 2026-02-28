package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.AgreementEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E {

    public AgreementEntity agreement;

    public AgreementEntity getAgreement() {
        return agreement;
    } 

    public void setAgreement(AgreementEntity agreement) {
        this.agreement = agreement; 
    } 

}
