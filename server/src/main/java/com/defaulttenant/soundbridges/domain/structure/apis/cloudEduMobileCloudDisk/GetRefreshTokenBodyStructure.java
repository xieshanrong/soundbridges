package com.defaulttenant.soundbridges.domain.structure.apis.cloudEduMobileCloudDisk; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GetRefreshTokenBodyStructure {

    public String appId;

    public String appSecret;

    public String refreshToken;

    public String getAppId() {
        return appId;
    } 

    public void setAppId(String appId) {
        this.appId = appId; 
    } 

    public String getAppSecret() {
        return appSecret;
    } 

    public void setAppSecret(String appSecret) {
        this.appSecret = appSecret; 
    } 

    public String getRefreshToken() {
        return refreshToken;
    } 

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken; 
    } 

}
