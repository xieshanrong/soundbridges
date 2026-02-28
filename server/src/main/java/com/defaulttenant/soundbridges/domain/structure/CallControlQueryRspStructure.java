package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CallControlQueryRspStructure {

    public String code;

    public String message;

    public String streamUrl;

    public String model;

    public Long direction;

    public TtsStructure tts;

    public String displayNo;

    public String realCalledNo;

    public String engineId;

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getMessage() {
        return message;
    } 

    public void setMessage(String message) {
        this.message = message; 
    } 

    public String getStreamUrl() {
        return streamUrl;
    } 

    public void setStreamUrl(String streamUrl) {
        this.streamUrl = streamUrl; 
    } 

    public String getModel() {
        return model;
    } 

    public void setModel(String model) {
        this.model = model; 
    } 

    public Long getDirection() {
        return direction;
    } 

    public void setDirection(Long direction) {
        this.direction = direction; 
    } 

    public TtsStructure getTts() {
        return tts;
    } 

    public void setTts(TtsStructure tts) {
        this.tts = tts; 
    } 

    public String getDisplayNo() {
        return displayNo;
    } 

    public void setDisplayNo(String displayNo) {
        this.displayNo = displayNo; 
    } 

    public String getRealCalledNo() {
        return realCalledNo;
    } 

    public void setRealCalledNo(String realCalledNo) {
        this.realCalledNo = realCalledNo; 
    } 

    public String getEngineId() {
        return engineId;
    } 

    public void setEngineId(String engineId) {
        this.engineId = engineId; 
    } 

}
