package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE {

    public SoundMaterialConfigEntity soundMaterialConfig;

    public SoundMaterialConfigEntity getSoundMaterialConfig() {
        return soundMaterialConfig;
    } 

    public void setSoundMaterialConfig(SoundMaterialConfigEntity soundMaterialConfig) {
        this.soundMaterialConfig = soundMaterialConfig; 
    } 

}
