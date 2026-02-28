package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundActivityWhitelistEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_003DD2C861094519784E497195EE1E2A {

    public SoundActivityWhitelistEntity soundActivityWhitelist;

    public SoundActivityWhitelistEntity getSoundActivityWhitelist() {
        return soundActivityWhitelist;
    } 

    public void setSoundActivityWhitelist(SoundActivityWhitelistEntity soundActivityWhitelist) {
        this.soundActivityWhitelist = soundActivityWhitelist; 
    } 

}
