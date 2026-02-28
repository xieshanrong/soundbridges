package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.AsrMultiModelDataEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_4AD2A2F8B37232A4A99CFF5EFCF5E8B2 {

    public AsrMultiModelDataEntity asrMultiModelData;

    public AsrMultiModelDataEntity getAsrMultiModelData() {
        return asrMultiModelData;
    } 

    public void setAsrMultiModelData(AsrMultiModelDataEntity asrMultiModelData) {
        this.asrMultiModelData = asrMultiModelData; 
    } 

}
