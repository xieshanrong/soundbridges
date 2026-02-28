package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 

public class CreateOrUpdateRegistrationLoginCustomizeControllerDto {

    public UserEnrollmentEntity addParam;

    public UserEnrollmentEntity getAddParam() {
        return addParam;
    } 

    public void setAddParam(UserEnrollmentEntity addParam) {
        this.addParam = addParam; 
    } 

}
