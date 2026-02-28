package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.UserBlessingPromptEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0A129AE3CE60F1D6F3DFFF80C77AAEAF {

    public UserBlessingPromptEntity userBlessingPrompt;

    public UserBlessingPromptEntity getUserBlessingPrompt() {
        return userBlessingPrompt;
    } 

    public void setUserBlessingPrompt(UserBlessingPromptEntity userBlessingPrompt) {
        this.userBlessingPrompt = userBlessingPrompt; 
    } 

}
