package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_3BB1894C573E7D82DC6A092B178D986C {

    public AnonymousStructure_FC9337E4F9FEB0E16B9D7E5FD16650E7 userModelSet;

    public AnonymousStructure_FC9337E4F9FEB0E16B9D7E5FD16650E7 getUserModelSet() {
        return userModelSet;
    } 

    public void setUserModelSet(AnonymousStructure_FC9337E4F9FEB0E16B9D7E5FD16650E7 userModelSet) {
        this.userModelSet = userModelSet; 
    } 

}
