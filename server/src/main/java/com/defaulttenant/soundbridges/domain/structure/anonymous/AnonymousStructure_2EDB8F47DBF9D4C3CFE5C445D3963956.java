package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentWhitelistEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956 {

    public UserEnrollmentWhitelistEntity userEnrollmentWhitelist;

    public UserEnrollmentWhitelistEntity getUserEnrollmentWhitelist() {
        return userEnrollmentWhitelist;
    } 

    public void setUserEnrollmentWhitelist(UserEnrollmentWhitelistEntity userEnrollmentWhitelist) {
        this.userEnrollmentWhitelist = userEnrollmentWhitelist; 
    } 

}
