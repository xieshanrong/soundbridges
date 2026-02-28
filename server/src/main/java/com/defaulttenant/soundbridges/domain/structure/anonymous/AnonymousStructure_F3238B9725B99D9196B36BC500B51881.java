package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F3238B9725B99D9196B36BC500B51881 {

    public AnonymousStructure_37BE97A4EC896BE61D5F7407773745B0 newCallSubscriptions;

    public AnonymousStructure_37BE97A4EC896BE61D5F7407773745B0 getNewCallSubscriptions() {
        return newCallSubscriptions;
    } 

    public void setNewCallSubscriptions(AnonymousStructure_37BE97A4EC896BE61D5F7407773745B0 newCallSubscriptions) {
        this.newCallSubscriptions = newCallSubscriptions; 
    } 

}
