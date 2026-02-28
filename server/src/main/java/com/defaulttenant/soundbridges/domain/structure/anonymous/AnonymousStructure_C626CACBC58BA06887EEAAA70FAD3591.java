package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.UserWaringEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591 {

    public UserWaringEntity userWaring;

    public UserWaringEntity getUserWaring() {
        return userWaring;
    } 

    public void setUserWaring(UserWaringEntity userWaring) {
        this.userWaring = userWaring; 
    } 

}
