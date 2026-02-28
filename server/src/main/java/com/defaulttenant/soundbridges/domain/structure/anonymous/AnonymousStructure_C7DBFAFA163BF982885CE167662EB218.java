package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C7DBFAFA163BF982885CE167662EB218 {

    public UserModelSetEntity userModelSet;

    public UserModelSetEntity getUserModelSet() {
        return userModelSet;
    } 

    public void setUserModelSet(UserModelSetEntity userModelSet) {
        this.userModelSet = userModelSet; 
    } 

}
