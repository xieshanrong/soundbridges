package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.MessageTokenEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26 {

    public MessageTokenEntity messageToken;

    public MessageTokenEntity getMessageToken() {
        return messageToken;
    } 

    public void setMessageToken(MessageTokenEntity messageToken) {
        this.messageToken = messageToken; 
    } 

}
