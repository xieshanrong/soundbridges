package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_D9DE0BD837DF70EE6F3D0AA9BB053AFA {

    public AnonymousStructure_99F30D8C7176DAE95894A4AC499E93A2 soundActivity;

    public AnonymousStructure_99F30D8C7176DAE95894A4AC499E93A2 getSoundActivity() {
        return soundActivity;
    } 

    public void setSoundActivity(AnonymousStructure_99F30D8C7176DAE95894A4AC499E93A2 soundActivity) {
        this.soundActivity = soundActivity; 
    } 

}
