package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_790493349450224CCDCB17CE804AB3B6 {

    public AnonymousStructure_024EC79C30039C72CB46A9DEA17B2254 soundActivity;

    public AnonymousStructure_024EC79C30039C72CB46A9DEA17B2254 getSoundActivity() {
        return soundActivity;
    } 

    public void setSoundActivity(AnonymousStructure_024EC79C30039C72CB46A9DEA17B2254 soundActivity) {
        this.soundActivity = soundActivity; 
    } 

}
