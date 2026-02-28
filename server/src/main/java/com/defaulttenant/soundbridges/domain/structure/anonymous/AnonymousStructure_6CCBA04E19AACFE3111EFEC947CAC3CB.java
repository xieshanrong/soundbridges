package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB {

    public AnonymousStructure_6A327733266B36A105D4C97608CF014B materialDetail;

    public AnonymousStructure_7C426F848C99F16B6AE600332D24A7E9 materialRecordFrequency;

    public AnonymousStructure_6A327733266B36A105D4C97608CF014B getMaterialDetail() {
        return materialDetail;
    } 

    public void setMaterialDetail(AnonymousStructure_6A327733266B36A105D4C97608CF014B materialDetail) {
        this.materialDetail = materialDetail; 
    } 

    public AnonymousStructure_7C426F848C99F16B6AE600332D24A7E9 getMaterialRecordFrequency() {
        return materialRecordFrequency;
    } 

    public void setMaterialRecordFrequency(AnonymousStructure_7C426F848C99F16B6AE600332D24A7E9 materialRecordFrequency) {
        this.materialRecordFrequency = materialRecordFrequency; 
    } 

}
