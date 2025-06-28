package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 

public class AddUserInfoCustomizeControllerDto {

    public LCAPUser userInfo;

    public LCAPUser getUserInfo() {
        return userInfo;
    } 

    public void setUserInfo(LCAPUser userInfo) {
        this.userInfo = userInfo; 
    } 

}
