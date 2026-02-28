package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.ConfigTypeEnum; 

public class GetPromptCustomizeControllerDto {

    public ConfigTypeEnum type;

    public ConfigTypeEnum getType() {
        return type;
    } 

    public void setType(ConfigTypeEnum type) {
        this.type = type; 
    } 

}
