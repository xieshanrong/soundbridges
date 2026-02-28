package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8 {

    public UserModelSetEntity userModelSet;

    public LCAPUser lCAPUser;

    public UserModelSetEntity getUserModelSet() {
        return userModelSet;
    } 

    public void setUserModelSet(UserModelSetEntity userModelSet) {
        this.userModelSet = userModelSet; 
    } 

    public LCAPUser getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(LCAPUser lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

}
