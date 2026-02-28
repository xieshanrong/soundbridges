package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5B51257590EE21FE910F722DD918D1CB {

    public AnonymousStructure_C404F49F8281E11E72D3BF7D486A2886 soundActivity;

    public AnonymousStructure_C404F49F8281E11E72D3BF7D486A2886 getSoundActivity() {
        return soundActivity;
    } 

    public void setSoundActivity(AnonymousStructure_C404F49F8281E11E72D3BF7D486A2886 soundActivity) {
        this.soundActivity = soundActivity; 
    } 

}
