package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.enumeration.FunctionStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FunctionIdConfigFilterStructure {

    public String functionId;

    public String functionName;

    public FunctionStatusEnum functionStatus;

    public ZonedDateTime createStartTime;

    public ZonedDateTime createEndTime;

    public ZonedDateTime updateStartTime;

    public ZonedDateTime updateEndTime;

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

    public FunctionStatusEnum getFunctionStatus() {
        return functionStatus;
    } 

    public void setFunctionStatus(FunctionStatusEnum functionStatus) {
        this.functionStatus = functionStatus; 
    } 

    public ZonedDateTime getCreateStartTime() {
        return createStartTime;
    } 

    public void setCreateStartTime(ZonedDateTime createStartTime) {
        this.createStartTime = createStartTime; 
    } 

    public ZonedDateTime getCreateEndTime() {
        return createEndTime;
    } 

    public void setCreateEndTime(ZonedDateTime createEndTime) {
        this.createEndTime = createEndTime; 
    } 

    public ZonedDateTime getUpdateStartTime() {
        return updateStartTime;
    } 

    public void setUpdateStartTime(ZonedDateTime updateStartTime) {
        this.updateStartTime = updateStartTime; 
    } 

    public ZonedDateTime getUpdateEndTime() {
        return updateEndTime;
    } 

    public void setUpdateEndTime(ZonedDateTime updateEndTime) {
        this.updateEndTime = updateEndTime; 
    } 

}
