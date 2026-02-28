package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.BtnShowEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_57CBBA35A4D38579A06EA690DC9F3565 {

    public BtnShowEnumEnum btnVideoOrAudio;

    public BtnShowEnumEnum getBtnVideoOrAudio() {
        return btnVideoOrAudio;
    } 

    public void setBtnVideoOrAudio(BtnShowEnumEnum btnVideoOrAudio) {
        this.btnVideoOrAudio = btnVideoOrAudio; 
    } 

}
