package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class NewCallRspStructure {

    @Label("消息模板ID")
    public String messageTemplateId;

    @Label("视频模板ID")
    public String videoTemplateId;

    @Label("类型")
    public String party;

    @Label("音频流")
    public String audioStreamUrl;

    @Label("订购号")
    public String ph;

    @Label("对方号")
    public String otherPh;

    @Label("订购者翻译id")
    public String translateId;

    @Label("对方翻译ID")
    public String otherTranslateId;

    public String videoApplicationStreamUrl;

    public String audioApplicationStreamUrl;

    public String otherVideoApplicationStreamUrl;

    public String otherAudioApplicationStreamUrl;

    public String controlApplicationUrl;

    public String otherControlApplicationUrl;

    public String callIdentifier;

    public String getMessageTemplateId() {
        return messageTemplateId;
    } 

    public void setMessageTemplateId(String messageTemplateId) {
        this.messageTemplateId = messageTemplateId; 
    } 

    public String getVideoTemplateId() {
        return videoTemplateId;
    } 

    public void setVideoTemplateId(String videoTemplateId) {
        this.videoTemplateId = videoTemplateId; 
    } 

    public String getParty() {
        return party;
    } 

    public void setParty(String party) {
        this.party = party; 
    } 

    public String getAudioStreamUrl() {
        return audioStreamUrl;
    } 

    public void setAudioStreamUrl(String audioStreamUrl) {
        this.audioStreamUrl = audioStreamUrl; 
    } 

    public String getPh() {
        return ph;
    } 

    public void setPh(String ph) {
        this.ph = ph; 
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

    public String getVideoApplicationStreamUrl() {
        return videoApplicationStreamUrl;
    } 

    public void setVideoApplicationStreamUrl(String videoApplicationStreamUrl) {
        this.videoApplicationStreamUrl = videoApplicationStreamUrl; 
    } 

    public String getAudioApplicationStreamUrl() {
        return audioApplicationStreamUrl;
    } 

    public void setAudioApplicationStreamUrl(String audioApplicationStreamUrl) {
        this.audioApplicationStreamUrl = audioApplicationStreamUrl; 
    } 

    public String getOtherVideoApplicationStreamUrl() {
        return otherVideoApplicationStreamUrl;
    } 

    public void setOtherVideoApplicationStreamUrl(String otherVideoApplicationStreamUrl) {
        this.otherVideoApplicationStreamUrl = otherVideoApplicationStreamUrl; 
    } 

    public String getOtherAudioApplicationStreamUrl() {
        return otherAudioApplicationStreamUrl;
    } 

    public void setOtherAudioApplicationStreamUrl(String otherAudioApplicationStreamUrl) {
        this.otherAudioApplicationStreamUrl = otherAudioApplicationStreamUrl; 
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

    public String getCallIdentifier() {
        return callIdentifier;
    } 

    public void setCallIdentifier(String callIdentifier) {
        this.callIdentifier = callIdentifier; 
    } 

}
