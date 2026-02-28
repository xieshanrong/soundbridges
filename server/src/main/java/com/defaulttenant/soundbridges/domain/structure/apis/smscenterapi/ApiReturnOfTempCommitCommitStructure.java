package com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfTempCommitCommitStructure {

    public Long code;

    public String msg = "";

    public String data = "";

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

    public String getData() {
        return data;
    } 

    public void setData(String data) {
        this.data = data; 
    } 

}
