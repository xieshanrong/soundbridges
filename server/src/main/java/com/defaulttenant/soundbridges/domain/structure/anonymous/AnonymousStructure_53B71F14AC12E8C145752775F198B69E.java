package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_53B71F14AC12E8C145752775F198B69E {

    public AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA videoBusinessCardsSetting;

    public AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA getVideoBusinessCardsSetting() {
        return videoBusinessCardsSetting;
    } 

    public void setVideoBusinessCardsSetting(AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA videoBusinessCardsSetting) {
        this.videoBusinessCardsSetting = videoBusinessCardsSetting; 
    } 

}
