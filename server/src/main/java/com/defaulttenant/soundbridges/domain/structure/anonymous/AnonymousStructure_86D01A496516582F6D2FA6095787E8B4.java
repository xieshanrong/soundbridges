package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_86D01A496516582F6D2FA6095787E8B4 {

    public SoundMaterialConfigEntity soundMaterialConfig;

    public SoundTaskConfigEntity soundTaskConfig;

    public SoundMaterialConfigEntity getSoundMaterialConfig() {
        return soundMaterialConfig;
    } 

    public void setSoundMaterialConfig(SoundMaterialConfigEntity soundMaterialConfig) {
        this.soundMaterialConfig = soundMaterialConfig; 
    } 

    public SoundTaskConfigEntity getSoundTaskConfig() {
        return soundTaskConfig;
    } 

    public void setSoundTaskConfig(SoundTaskConfigEntity soundTaskConfig) {
        this.soundTaskConfig = soundTaskConfig; 
    } 

}
