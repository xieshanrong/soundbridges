package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 

public class AddUserInfoLoginComponentCustomizeControllerDto {

    public LCAPUser userInfo;

    public String code;

    public LCAPUser getUserInfo() {
        return userInfo;
    } 

    public void setUserInfo(LCAPUser userInfo) {
        this.userInfo = userInfo; 
    } 

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

}
