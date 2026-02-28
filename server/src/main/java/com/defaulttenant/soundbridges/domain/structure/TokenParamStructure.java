package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TokenParamStructure {

    public SoundBridgesTempTokenEntity user;

    public Boolean isValue;

    public SoundBridgesTempTokenEntity getUser() {
        return user;
    } 

    public void setUser(SoundBridgesTempTokenEntity user) {
        this.user = user; 
    } 

    public Boolean getIsValue() {
        return isValue;
    } 

    public void setIsValue(Boolean isValue) {
        this.isValue = isValue; 
    } 

}
