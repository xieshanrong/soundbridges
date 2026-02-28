package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class NewCallReqStructure {

    @Label("手机号")
    public String phone;

    @Label("唯一标识")
    public String callIdentifier;

    @Label("类型")
    public String party;

    @Label("音频流")
    public String audioStreamUrl;

    @Label("处理类型")
    public String type;

    @Label("对方号码")
    public String otherPh;

    @Label("订购者翻译id")
    public String translateId;

    @Label("对方翻译ID")
    public String otherTranslateId;

    public String videoApplicationStreamUrl;

    public String audioApplicationStreamUrl;

    public String otherVideoApplicationStreamUrl;

    public String otherAudioApplicationStreamUrl;

    public String otherControlApplicationUrl;

    public String controlApplicationUrl;

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public String getCallIdentifier() {
        return callIdentifier;
    } 

    public void setCallIdentifier(String callIdentifier) {
        this.callIdentifier = callIdentifier; 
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

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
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

    public String getOtherControlApplicationUrl() {
        return otherControlApplicationUrl;
    } 

    public void setOtherControlApplicationUrl(String otherControlApplicationUrl) {
        this.otherControlApplicationUrl = otherControlApplicationUrl; 
    } 

    public String getControlApplicationUrl() {
        return controlApplicationUrl;
    } 

    public void setControlApplicationUrl(String controlApplicationUrl) {
        this.controlApplicationUrl = controlApplicationUrl; 
    } 

}
