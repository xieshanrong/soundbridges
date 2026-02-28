package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A5625FFAFC9D66D8DF865E3CC21C1CEA {

    public AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9 soundTaskConfig;

    public AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9 getSoundTaskConfig() {
        return soundTaskConfig;
    } 

    public void setSoundTaskConfig(AnonymousStructure_1EF6F606ED2ED93CE38D784B1A19D4D9 soundTaskConfig) {
        this.soundTaskConfig = soundTaskConfig; 
    } 

}
