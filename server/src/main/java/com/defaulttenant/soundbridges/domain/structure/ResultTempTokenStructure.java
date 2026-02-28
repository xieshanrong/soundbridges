package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ResultTempTokenStructure {

    public Long code;

    public String msg;

    public SoundBridgesTempTokenEntity tempToken;

    public Long getCode() {
        return code;
    } 

    public void setCode(Long code) {
        this.code = code; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public SoundBridgesTempTokenEntity getTempToken() {
        return tempToken;
    } 

    public void setTempToken(SoundBridgesTempTokenEntity tempToken) {
        this.tempToken = tempToken; 
    } 

}
