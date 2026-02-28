package com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ContentStructure {

    public Audio_urlStructure audio_url;

    public String text;

    public String type;

    public Audio_urlStructure video_url;

    public Audio_urlStructure image_url;

    public Audio_urlStructure getAudio_url() {
        return audio_url;
    } 

    public void setAudio_url(Audio_urlStructure audio_url) {
        this.audio_url = audio_url; 
    } 

    public String getText() {
        return text;
    } 

    public void setText(String text) {
        this.text = text; 
    } 

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
    } 

    public Audio_urlStructure getVideo_url() {
        return video_url;
    } 

    public void setVideo_url(Audio_urlStructure video_url) {
        this.video_url = video_url; 
    } 

    public Audio_urlStructure getImage_url() {
        return image_url;
    } 

    public void setImage_url(Audio_urlStructure image_url) {
        this.image_url = image_url; 
    } 

}
