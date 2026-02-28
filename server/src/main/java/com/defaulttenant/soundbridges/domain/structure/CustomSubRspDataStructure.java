package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CustomSubRspDataStructure {

    @Label("体验时长（分钟）")
    public String expirationDate;

    @Label("主叫号码")
    public String msg;

    public String code;

    public String getExpirationDate() {
        return expirationDate;
    } 

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

}
