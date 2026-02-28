package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A105FCC1BE9EC4A6126A88AEBCFDFDC7 {

    public String ph;

    public String party;

    public String callIdentifier;

    public String audioAtreamUrl;

    public String otherPh;

    public String translateId;

    public String otherTranslateId;

    public String controlApplicationUrl;

    public String otherControlApplicationUrl;

    public String getPh() {
        return ph;
    } 

    public void setPh(String ph) {
        this.ph = ph; 
    } 

    public String getParty() {
        return party;
    } 

    public void setParty(String party) {
        this.party = party; 
    } 

    public String getCallIdentifier() {
        return callIdentifier;
    } 

    public void setCallIdentifier(String callIdentifier) {
        this.callIdentifier = callIdentifier; 
    } 

    public String getAudioAtreamUrl() {
        return audioAtreamUrl;
    } 

    public void setAudioAtreamUrl(String audioAtreamUrl) {
        this.audioAtreamUrl = audioAtreamUrl; 
    } 

    public String getOtherPh() {
        return otherPh;
    } 

    public void setOtherPh(String otherPh) {
        this.otherPh = otherPh; 
    } 

    public String getTranslateId() {
        return translateId;
    } 

    public void setTranslateId(String translateId) {
        this.translateId = translateId; 
    } 

    public String getOtherTranslateId() {
        return otherTranslateId;
    } 

    public void setOtherTranslateId(String otherTranslateId) {
        this.otherTranslateId = otherTranslateId; 
    } 

    public String getControlApplicationUrl() {
        return controlApplicationUrl;
    } 

    public void setControlApplicationUrl(String controlApplicationUrl) {
        this.controlApplicationUrl = controlApplicationUrl; 
    } 

    public String getOtherControlApplicationUrl() {
        return otherControlApplicationUrl;
    } 

    public void setOtherControlApplicationUrl(String otherControlApplicationUrl) {
        this.otherControlApplicationUrl = otherControlApplicationUrl; 
    } 

}
