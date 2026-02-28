package com.defaulttenant.soundbridges.domain.structure.apis.cloudEduMobileCloudDisk; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfGetRefreshTokenStructure {

    public Long code;

    public String message = "";

    public RefreshTokenStructure data;

    public Long getCode() {
        return code;
    } 

    public void setCode(Long code) {
        this.code = code; 
    } 

    public String getMessage() {
        return message;
    } 

    public void setMessage(String message) {
        this.message = message; 
    } 

    public RefreshTokenStructure getData() {
        return data;
    } 

    public void setData(RefreshTokenStructure data) {
        this.data = data; 
    } 

}
