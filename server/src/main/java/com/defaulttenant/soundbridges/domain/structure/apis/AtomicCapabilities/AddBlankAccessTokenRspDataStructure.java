package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AddBlankAccessTokenRspDataStructure {

    public String code;

    public String msg;

    public AddBlankAccessTokenDataStructure data;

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

    public AddBlankAccessTokenDataStructure getData() {
        return data;
    } 

    public void setData(AddBlankAccessTokenDataStructure data) {
        this.data = data; 
    } 

}
