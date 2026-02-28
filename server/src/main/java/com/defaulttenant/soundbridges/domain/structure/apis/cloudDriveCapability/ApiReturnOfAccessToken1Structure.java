package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfAccessToken1Structure {

    public Long code;

    public String message = "";

    public TokenRspDataStructure data;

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

    public TokenRspDataStructure getData() {
        return data;
    } 

    public void setData(TokenRspDataStructure data) {
        this.data = data; 
    } 

}
