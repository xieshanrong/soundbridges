package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.structure.UserReqStructure; 

public class ExportUserManagementTableCustomizeControllerDto {

    public UserReqStructure userReq;

    public UserReqStructure getUserReq() {
        return userReq;
    } 

    public void setUserReq(UserReqStructure userReq) {
        this.userReq = userReq; 
    } 

}
