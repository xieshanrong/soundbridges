package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentFailureListEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3 {

    public UserEnrollmentFailureListEntity userEnrollmentFailureList;

    public UserEnrollmentFailureListEntity getUserEnrollmentFailureList() {
        return userEnrollmentFailureList;
    } 

    public void setUserEnrollmentFailureList(UserEnrollmentFailureListEntity userEnrollmentFailureList) {
        this.userEnrollmentFailureList = userEnrollmentFailureList; 
    } 

}
