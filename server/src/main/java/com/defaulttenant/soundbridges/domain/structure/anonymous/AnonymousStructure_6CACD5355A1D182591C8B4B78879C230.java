package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6CACD5355A1D182591C8B4B78879C230 {

    public UserEnrollmentEntity userEnrollment;

    public UserEnrollmentEntity getUserEnrollment() {
        return userEnrollment;
    } 

    public void setUserEnrollment(UserEnrollmentEntity userEnrollment) {
        this.userEnrollment = userEnrollment; 
    } 

}
