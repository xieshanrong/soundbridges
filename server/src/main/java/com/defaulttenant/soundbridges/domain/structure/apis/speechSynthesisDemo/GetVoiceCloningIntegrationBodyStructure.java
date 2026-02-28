package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GetVoiceCloningIntegrationBodyStructure {

    public String text;

    public String uid;

    public String sessionId;

    public String audio;

    public String ref_text;

    public String speed;

    public String pitch;

    public String getText() {
        return text;
    } 

    public void setText(String text) {
        this.text = text; 
    } 

    public String getUid() {
        return uid;
    } 

    public void setUid(String uid) {
        this.uid = uid; 
    } 

    public String getSessionId() {
        return sessionId;
    } 

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId; 
    } 

    public String getAudio() {
        return audio;
    } 

    public void setAudio(String audio) {
        this.audio = audio; 
    } 

    public String getRef_text() {
        return ref_text;
    } 

    public void setRef_text(String ref_text) {
        this.ref_text = ref_text; 
    } 

    public String getSpeed() {
        return speed;
    } 

    public void setSpeed(String speed) {
        this.speed = speed; 
    } 

    public String getPitch() {
        return pitch;
    } 

    public void setPitch(String pitch) {
        this.pitch = pitch; 
    } 

}
