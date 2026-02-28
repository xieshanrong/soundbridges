package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_56C83F2AD39CAB87E6260D94EA9E4887 {

    public AnonymousStructure_F694BB091B1C0A9F27183BA09B643903 agreement;

    public AnonymousStructure_F694BB091B1C0A9F27183BA09B643903 getAgreement() {
        return agreement;
    } 

    public void setAgreement(AnonymousStructure_F694BB091B1C0A9F27183BA09B643903 agreement) {
        this.agreement = agreement; 
    } 

}
