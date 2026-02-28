package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E {

    public AnonymousStructure_746AB9CB332C46E7EB8048731A3BBB2F videoBusinessCardsConfig;

    public AnonymousStructure_746AB9CB332C46E7EB8048731A3BBB2F getVideoBusinessCardsConfig() {
        return videoBusinessCardsConfig;
    } 

    public void setVideoBusinessCardsConfig(AnonymousStructure_746AB9CB332C46E7EB8048731A3BBB2F videoBusinessCardsConfig) {
        this.videoBusinessCardsConfig = videoBusinessCardsConfig; 
    } 

}
