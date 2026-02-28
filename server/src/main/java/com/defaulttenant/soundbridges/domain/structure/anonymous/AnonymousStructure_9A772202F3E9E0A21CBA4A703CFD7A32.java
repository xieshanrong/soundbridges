package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_9A772202F3E9E0A21CBA4A703CFD7A32 {

    public AnonymousStructure_FE74AAFE79DAC896980169FEA0A228A6 soundUserSubtask;

    public AnonymousStructure_FE74AAFE79DAC896980169FEA0A228A6 getSoundUserSubtask() {
        return soundUserSubtask;
    } 

    public void setSoundUserSubtask(AnonymousStructure_FE74AAFE79DAC896980169FEA0A228A6 soundUserSubtask) {
        this.soundUserSubtask = soundUserSubtask; 
    } 

}
