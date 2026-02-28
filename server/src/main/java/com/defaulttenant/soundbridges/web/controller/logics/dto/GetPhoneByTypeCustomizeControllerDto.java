package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.CallPhoneTypeEnum; 

public class GetPhoneByTypeCustomizeControllerDto {

    public CallPhoneTypeEnum type;

    public CallPhoneTypeEnum getType() {
        return type;
    } 

    public void setType(CallPhoneTypeEnum type) {
        this.type = type; 
    } 

}
