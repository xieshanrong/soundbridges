package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class RealTimeTranslationRespStructure {

    public String errorCode;

    public String errorMsg;

    @Label("结果集String")
    public String result;

    public String sid;

    public String getErrorCode() {
        return errorCode;
    } 

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode; 
    } 

    public String getErrorMsg() {
        return errorMsg;
    } 

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg; 
    } 

    public String getResult() {
        return result;
    } 

    public void setResult(String result) {
        this.result = result; 
    } 

    public String getSid() {
        return sid;
    } 

    public void setSid(String sid) {
        this.sid = sid; 
    } 

}
