package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A08728781080BA0EB11666ECF73192C4 {

    public AnonymousStructure_C15692C947CBCEA80A8FC965F872C8C3 userEnrollment;

    public AnonymousStructure_C15692C947CBCEA80A8FC965F872C8C3 getUserEnrollment() {
        return userEnrollment;
    } 

    public void setUserEnrollment(AnonymousStructure_C15692C947CBCEA80A8FC965F872C8C3 userEnrollment) {
        this.userEnrollment = userEnrollment; 
    } 

}
