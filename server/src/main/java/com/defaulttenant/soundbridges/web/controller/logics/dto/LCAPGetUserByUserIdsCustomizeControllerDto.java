package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import java.util.List; 

public class LCAPGetUserByUserIdsCustomizeControllerDto {

    public List<String> userIds;

    public List<String> getUserIds() {
        return userIds;
    } 

    public void setUserIds(List<String> userIds) {
        this.userIds = userIds; 
    } 

}
