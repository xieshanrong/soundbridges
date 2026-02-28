package com.defaulttenant.soundbridges.domain.structure.apis.cloudEduMobileCloudDisk; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class RefreshTokenStructure {

    public String accessToken;

    public Long expiresIn;

    public String getAccessToken() {
        return accessToken;
    } 

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken; 
    } 

    public Long getExpiresIn() {
        return expiresIn;
    } 

    public void setExpiresIn(Long expiresIn) {
        this.expiresIn = expiresIn; 
    } 

}
