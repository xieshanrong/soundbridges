package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class UpdateMaterialCustomizeControllerDto {

    public String materialUrl;

    public Boolean materialBoolean;

    public String getMaterialUrl() {
        return materialUrl;
    } 

    public void setMaterialUrl(String materialUrl) {
        this.materialUrl = materialUrl; 
    } 

    public Boolean getMaterialBoolean() {
        return materialBoolean;
    } 

    public void setMaterialBoolean(Boolean materialBoolean) {
        this.materialBoolean = materialBoolean; 
    } 

}
