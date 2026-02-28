package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.domain.enumeration.WhiteListStausEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class WhiteListFilterStructure {

    @Label("手机号码")
    public String phone;

    @Label("创建开始时间")
    public ZonedDateTime createStartTime;

    @Label("创建结束时间")
    public ZonedDateTime createEndTime;

    @Label("更新开始时间")
    public ZonedDateTime updateStartTime;

    @Label("更新结束时间")
    public ZonedDateTime updateEndTime;

    @Label("启用状态")
    public WhiteListStausEnum whiteStatus;

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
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

    public WhiteListStausEnum getWhiteStatus() {
        return whiteStatus;
    } 

    public void setWhiteStatus(WhiteListStausEnum whiteStatus) {
        this.whiteStatus = whiteStatus; 
    } 

}
