package com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TextVoiceOriginalDataStructure {

    public String text;

    public String codec;

    public String notifyUrl;

    public String getText() {
        return text;
    } 

    public void setText(String text) {
        this.text = text; 
    } 

    public String getCodec() {
        return codec;
    } 

    public void setCodec(String codec) {
        this.codec = codec; 
    } 

    public String getNotifyUrl() {
        return notifyUrl;
    } 

    public void setNotifyUrl(String notifyUrl) {
        this.notifyUrl = notifyUrl; 
    } 

}
