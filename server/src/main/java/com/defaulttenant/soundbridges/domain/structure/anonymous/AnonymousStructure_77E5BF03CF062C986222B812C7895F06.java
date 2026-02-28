package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_77E5BF03CF062C986222B812C7895F06 {

    public Long hasShared;

    public Long status;

    public Long getHasShared() {
        return hasShared;
    } 

    public void setHasShared(Long hasShared) {
        this.hasShared = hasShared; 
    } 

    public Long getStatus() {
        return status;
    } 

    public void setStatus(Long status) {
        this.status = status; 
    } 

}
