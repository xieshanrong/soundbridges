package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.CallRecordsEntity; 

public class CreateCallRecordsCustomizeControllerDto {

    public CallRecordsEntity dto;

    public CallRecordsEntity getDto() {
        return dto;
    } 

    public void setDto(CallRecordsEntity dto) {
        this.dto = dto; 
    } 

}
