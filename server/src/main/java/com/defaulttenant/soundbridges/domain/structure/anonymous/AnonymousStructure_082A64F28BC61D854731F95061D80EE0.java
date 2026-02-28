package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_082A64F28BC61D854731F95061D80EE0 {

    public AnonymousStructure_F37680FD6B0716657AAC67620202E3B3 videoBusinessCardsSetting;

    public AnonymousStructure_F37680FD6B0716657AAC67620202E3B3 getVideoBusinessCardsSetting() {
        return videoBusinessCardsSetting;
    } 

    public void setVideoBusinessCardsSetting(AnonymousStructure_F37680FD6B0716657AAC67620202E3B3 videoBusinessCardsSetting) {
        this.videoBusinessCardsSetting = videoBusinessCardsSetting; 
    } 

}
