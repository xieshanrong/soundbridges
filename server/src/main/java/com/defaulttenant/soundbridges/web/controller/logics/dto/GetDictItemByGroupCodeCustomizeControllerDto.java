package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class GetDictItemByGroupCodeCustomizeControllerDto {

    public String userId;

    public String sysDictGroupCode;

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getSysDictGroupCode() {
        return sysDictGroupCode;
    } 

    public void setSysDictGroupCode(String sysDictGroupCode) {
        this.sysDictGroupCode = sysDictGroupCode; 
    } 

}
