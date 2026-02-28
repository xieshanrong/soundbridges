package com.defaulttenant.soundbridges.domain.structure.apis.IDaaS; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GetCertificateSecondPersonBodyStructure {

    public String req;

    public String getReq() {
        return req;
    } 

    public void setReq(String req) {
        this.req = req; 
    } 

}
