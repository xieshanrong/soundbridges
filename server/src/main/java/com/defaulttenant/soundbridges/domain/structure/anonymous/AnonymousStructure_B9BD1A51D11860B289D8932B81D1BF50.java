package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B9BD1A51D11860B289D8932B81D1BF50 {

    public AnonymousStructure_9F6A75E11A5AB0051603FB98AACC3C16 userEnrollment;

    public AnonymousStructure_9F6A75E11A5AB0051603FB98AACC3C16 getUserEnrollment() {
        return userEnrollment;
    } 

    public void setUserEnrollment(AnonymousStructure_9F6A75E11A5AB0051603FB98AACC3C16 userEnrollment) {
        this.userEnrollment = userEnrollment; 
    } 

}
