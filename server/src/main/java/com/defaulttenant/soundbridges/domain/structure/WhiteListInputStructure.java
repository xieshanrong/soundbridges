package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.enumeration.WhiteListStausEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class WhiteListInputStructure {

    public Long id;

    public String functionId;

    public String functionName;

    public String phone;

    public WhiteListStausEnum status;

    public String phoneNumber;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getFunctionId() {
        return functionId;
    } 

    public void setFunctionId(String functionId) {
        this.functionId = functionId; 
    } 

    public String getFunctionName() {
        return functionName;
    } 

    public void setFunctionName(String functionName) {
        this.functionName = functionName; 
    } 

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public WhiteListStausEnum getStatus() {
        return status;
    } 

    public void setStatus(WhiteListStausEnum status) {
        this.status = status; 
    } 

    public String getPhoneNumber() {
        return phoneNumber;
    } 

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber; 
    } 

}
