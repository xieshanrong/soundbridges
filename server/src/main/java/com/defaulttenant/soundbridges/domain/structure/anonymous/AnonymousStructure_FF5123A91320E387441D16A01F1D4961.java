package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsSettingEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_FF5123A91320E387441D16A01F1D4961 {

    public VideoBusinessCardsSettingEntity videoBusinessCardsSetting;

    public VideoBusinessCardsSettingEntity getVideoBusinessCardsSetting() {
        return videoBusinessCardsSetting;
    } 

    public void setVideoBusinessCardsSetting(VideoBusinessCardsSettingEntity videoBusinessCardsSetting) {
        this.videoBusinessCardsSetting = videoBusinessCardsSetting; 
    } 

}
