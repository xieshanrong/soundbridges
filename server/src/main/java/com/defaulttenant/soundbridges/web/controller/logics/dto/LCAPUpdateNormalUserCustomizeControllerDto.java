package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 

public class LCAPUpdateNormalUserCustomizeControllerDto {

    public LCAPUser user;

    public Boolean isUpdate;

    public LCAPUser getUser() {
        return user;
    } 

    public void setUser(LCAPUser user) {
        this.user = user; 
    } 

    public Boolean getIsUpdate() {
        return isUpdate;
    } 

    public void setIsUpdate(Boolean isUpdate) {
        this.isUpdate = isUpdate; 
    } 

}
