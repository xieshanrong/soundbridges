package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.structure.IDaasParamStructure; 

public class PersonalRealNameIDaaSCustomizeControllerDto {

    public IDaasParamStructure userData;

    public IDaasParamStructure getUserData() {
        return userData;
    } 

    public void setUserData(IDaasParamStructure userData) {
        this.userData = userData; 
    } 

}
