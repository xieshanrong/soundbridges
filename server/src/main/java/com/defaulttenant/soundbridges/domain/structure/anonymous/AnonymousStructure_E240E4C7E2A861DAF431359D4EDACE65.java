package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.TimbreSynthesisWhitelistEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65 {

    public TimbreSynthesisWhitelistEntity timbreSynthesisWhitelist;

    public TimbreSynthesisWhitelistEntity getTimbreSynthesisWhitelist() {
        return timbreSynthesisWhitelist;
    } 

    public void setTimbreSynthesisWhitelist(TimbreSynthesisWhitelistEntity timbreSynthesisWhitelist) {
        this.timbreSynthesisWhitelist = timbreSynthesisWhitelist; 
    } 

}
