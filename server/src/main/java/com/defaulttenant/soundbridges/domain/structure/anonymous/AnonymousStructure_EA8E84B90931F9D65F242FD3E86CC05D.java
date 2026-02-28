package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_EA8E84B90931F9D65F242FD3E86CC05D {

    public AnonymousStructure_C00358654BD75BC3BF8A67ACF603D0A5 soundTaskDetailConfig;

    public AnonymousStructure_C00358654BD75BC3BF8A67ACF603D0A5 getSoundTaskDetailConfig() {
        return soundTaskDetailConfig;
    } 

    public void setSoundTaskDetailConfig(AnonymousStructure_C00358654BD75BC3BF8A67ACF603D0A5 soundTaskDetailConfig) {
        this.soundTaskDetailConfig = soundTaskDetailConfig; 
    } 

}
