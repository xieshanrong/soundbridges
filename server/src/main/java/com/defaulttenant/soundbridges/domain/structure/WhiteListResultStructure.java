package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.enumeration.WhiteListStausEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class WhiteListResultStructure {

    public Long id;

    public String phone;

    public ZonedDateTime createdTime;

    public ZonedDateTime updatedTime;

    public String functionId;

    public String functionName;

    public WhiteListStausEnum status;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public ZonedDateTime getCreatedTime() {
        return createdTime;
    } 

    public void setCreatedTime(ZonedDateTime createdTime) {
        this.createdTime = createdTime; 
    } 

    public ZonedDateTime getUpdatedTime() {
        return updatedTime;
    } 

    public void setUpdatedTime(ZonedDateTime updatedTime) {
        this.updatedTime = updatedTime; 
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

    public WhiteListStausEnum getStatus() {
        return status;
    } 

    public void setStatus(WhiteListStausEnum status) {
        this.status = status; 
    } 

}
