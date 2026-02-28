package com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfQueryUserModelsStructure {

    public Long code;

    public String errMsg = "";

    public String seq = "";

    public QueryUserModelsResultsStructure body;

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

    public String getSeq() {
        return seq;
    } 

    public void setSeq(String seq) {
        this.seq = seq; 
    } 

    public QueryUserModelsResultsStructure getBody() {
        return body;
    } 

    public void setBody(QueryUserModelsResultsStructure body) {
        this.body = body; 
    } 

}
