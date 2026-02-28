package com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfDeleteUserModelStructure {

    public String seq = "";

    public String code = "";

    public String errMsg = "";

    public String body = "";

    public String getSeq() {
        return seq;
    } 

    public void setSeq(String seq) {
        this.seq = seq; 
    } 

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getErrMsg() {
        return errMsg;
    } 

    public void setErrMsg(String errMsg) {
        this.errMsg = errMsg; 
    } 

    public String getBody() {
        return body;
    } 

    public void setBody(String body) {
        this.body = body; 
    } 

}
