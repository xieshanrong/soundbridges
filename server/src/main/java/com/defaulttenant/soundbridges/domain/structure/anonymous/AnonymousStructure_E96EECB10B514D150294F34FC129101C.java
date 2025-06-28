package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_E96EECB10B514D150294F34FC129101C {

    public SoundBridgesTempTokenEntity soundBridgesTempToken;

    public SoundBridgesTempTokenEntity getSoundBridgesTempToken() {
        return soundBridgesTempToken;
    } 

    public void setSoundBridgesTempToken(SoundBridgesTempTokenEntity soundBridgesTempToken) {
        this.soundBridgesTempToken = soundBridgesTempToken; 
    } 

}
