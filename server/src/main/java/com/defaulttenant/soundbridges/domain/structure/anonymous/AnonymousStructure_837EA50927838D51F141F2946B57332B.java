package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_837EA50927838D51F141F2946B57332B {

    public AnonymousStructure_41E12317B9A3FCF32310C95F53CCD59F videoBusinessCardsConfig;

    public AnonymousStructure_41E12317B9A3FCF32310C95F53CCD59F getVideoBusinessCardsConfig() {
        return videoBusinessCardsConfig;
    } 

    public void setVideoBusinessCardsConfig(AnonymousStructure_41E12317B9A3FCF32310C95F53CCD59F videoBusinessCardsConfig) {
        this.videoBusinessCardsConfig = videoBusinessCardsConfig; 
    } 

}
