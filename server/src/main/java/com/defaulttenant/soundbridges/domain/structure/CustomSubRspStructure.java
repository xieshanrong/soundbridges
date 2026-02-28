package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CustomSubRspStructure {

    public String resultCode;

    public CustomSubRspDataStructure rspData;

    public String getResultCode() {
        return resultCode;
    } 

    public void setResultCode(String resultCode) {
        this.resultCode = resultCode; 
    } 

    public CustomSubRspDataStructure getRspData() {
        return rspData;
    } 

    public void setRspData(CustomSubRspDataStructure rspData) {
        this.rspData = rspData; 
    } 

}
