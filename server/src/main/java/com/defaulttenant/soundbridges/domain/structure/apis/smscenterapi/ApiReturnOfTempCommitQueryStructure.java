package com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfTempCommitQueryStructure {

    public Long code;

    public String msg = "";

    public Long data;

    public Long getCode() {
        return code;
    } 

    public void setCode(Long code) {
        this.code = code; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public Long getData() {
        return data;
    } 

    public void setData(Long data) {
        this.data = data; 
    } 

}
