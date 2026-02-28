package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfGetCertificatePersonStructure; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UserAuthStructure {

    public String code;

    public String msg;

    public ApiReturnOfGetCertificatePersonStructure data;

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public ApiReturnOfGetCertificatePersonStructure getData() {
        return data;
    } 

    public void setData(ApiReturnOfGetCertificatePersonStructure data) {
        this.data = data; 
    } 

}
