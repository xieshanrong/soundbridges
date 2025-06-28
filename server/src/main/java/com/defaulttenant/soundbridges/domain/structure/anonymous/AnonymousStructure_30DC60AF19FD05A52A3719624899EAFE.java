package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsConfigEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE {

    public VideoBusinessCardsConfigEntity videoBusinessCardsConfig;

    public VideoBusinessCardsConfigEntity getVideoBusinessCardsConfig() {
        return videoBusinessCardsConfig;
    } 

    public void setVideoBusinessCardsConfig(VideoBusinessCardsConfigEntity videoBusinessCardsConfig) {
        this.videoBusinessCardsConfig = videoBusinessCardsConfig; 
    } 

}
