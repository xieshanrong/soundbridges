package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A6432BA4F0970C7F18C94E4D683AFD2B {

    public AnonymousStructure_1CEBCAE36A07E8DDEE68BD27AE78B2A8 videoBusinessCardsConfig;

    public AnonymousStructure_1CEBCAE36A07E8DDEE68BD27AE78B2A8 getVideoBusinessCardsConfig() {
        return videoBusinessCardsConfig;
    } 

    public void setVideoBusinessCardsConfig(AnonymousStructure_1CEBCAE36A07E8DDEE68BD27AE78B2A8 videoBusinessCardsConfig) {
        this.videoBusinessCardsConfig = videoBusinessCardsConfig; 
    } 

}
