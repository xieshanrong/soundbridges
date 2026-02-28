package com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfGetTrainingStatusStructure {

    public Long code;

    public String errMsg = "";

    public GetTrainingStatusRspBodyStructure body;

    public String seq = "";

    public Long getCode() {
        return code;
    } 

    public void setCode(Long code) {
        this.code = code; 
    } 

    public String getErrMsg() {
        return errMsg;
    } 

    public void setErrMsg(String errMsg) {
        this.errMsg = errMsg; 
    } 

    public GetTrainingStatusRspBodyStructure getBody() {
        return body;
    } 

    public void setBody(GetTrainingStatusRspBodyStructure body) {
        this.body = body; 
    } 

    public String getSeq() {
        return seq;
    } 

    public void setSeq(String seq) {
        this.seq = seq; 
    } 

}
