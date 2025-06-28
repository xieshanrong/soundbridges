package com.defaulttenant.soundbridges.domain.structure.apis.HI_TrasPA; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfCalculateSingleScoreStructure {

    public String code = "";

    public String message = "";

    public SingleScoreStructure data;

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getMessage() {
        return message;
    } 

    public void setMessage(String message) {
        this.message = message; 
    } 

    public SingleScoreStructure getData() {
        return data;
    } 

    public void setData(SingleScoreStructure data) {
        this.data = data; 
    } 

}
