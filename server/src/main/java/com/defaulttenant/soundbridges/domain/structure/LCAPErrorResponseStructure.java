package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class LCAPErrorResponseStructure {

    public Object Data;

    public String ErrorType;

    public String Message;

    public Long Code;

    public Object getData() {
        return Data;
    } 

    public void setData(Object Data) {
        this.Data = Data; 
    } 

    public String getErrorType() {
        return ErrorType;
    } 

    public void setErrorType(String ErrorType) {
        this.ErrorType = ErrorType; 
    } 

    public String getMessage() {
        return Message;
    } 

    public void setMessage(String Message) {
        this.Message = Message; 
    } 

    public Long getCode() {
        return Code;
    } 

    public void setCode(Long Code) {
        this.Code = Code; 
    } 

}
