package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 

public class GetUserModelByIdCustomizeControllerDto {

    public UserModelSetEntity userModel;

    public UserModelSetEntity getUserModel() {
        return userModel;
    } 

    public void setUserModel(UserModelSetEntity userModel) {
        this.userModel = userModel; 
    } 

}
