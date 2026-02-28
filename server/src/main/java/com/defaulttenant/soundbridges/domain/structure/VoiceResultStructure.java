package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class VoiceResultStructure {

    public String code;

    public String msg;

    public String data;

    public String sessionId;

    public String audioId;

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public String getData() {
        return data;
    } 

    public void setData(String data) {
        this.data = data; 
    } 

    public String getSessionId() {
        return sessionId;
    } 

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId; 
    } 

    public String getAudioId() {
        return audioId;
    } 

    public void setAudioId(String audioId) {
        this.audioId = audioId; 
    } 

}
