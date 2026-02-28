package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AccessTokenRspDataStructure {

    public String accessToken;

    public String expiresIn;

    public String getAccessToken() {
        return accessToken;
    } 

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken; 
    } 

    public String getExpiresIn() {
        return expiresIn;
    } 

    public void setExpiresIn(String expiresIn) {
        this.expiresIn = expiresIn; 
    } 

}
