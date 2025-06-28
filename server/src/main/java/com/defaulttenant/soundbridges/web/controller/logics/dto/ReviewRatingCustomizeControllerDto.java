package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class ReviewRatingCustomizeControllerDto {

    public String text;

    public String content;

    public String audioRspUrl;

    public String getText() {
        return text;
    } 

    public void setText(String text) {
        this.text = text; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public String getAudioRspUrl() {
        return audioRspUrl;
    } 

    public void setAudioRspUrl(String audioRspUrl) {
        this.audioRspUrl = audioRspUrl; 
    } 

}
