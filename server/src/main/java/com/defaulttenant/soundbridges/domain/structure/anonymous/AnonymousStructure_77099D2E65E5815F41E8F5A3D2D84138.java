package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.UserWaringEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_77099D2E65E5815F41E8F5A3D2D84138 {

    public UserWaringEntity userWaring;

    public UserWaringEntity getUserWaring() {
        return userWaring;
    } 

    public void setUserWaring(UserWaringEntity userWaring) {
        this.userWaring = userWaring; 
    } 

}
