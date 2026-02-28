package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.domain.enumeration.InsideUserTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UserReqStructure {

    @Label("手机号码")
    public String phoneStr;

    @Label("用户ID")
    public String userId;

    @Label("首次登录时间开始时间")
    public ZonedDateTime firstLoginStartTime;

    @Label("最近一次登录时间开始时间")
    public ZonedDateTime lastLoginStartTime;

    public InsideUserTypeEnum insideUser;

    @Label("首次登录结束时间")
    public ZonedDateTime firstLoginEndTime;

    @Label("最后一次登录结束时间")
    public ZonedDateTime lastLoginEndTime;

    public String getPhoneStr() {
        return phoneStr;
    } 

    public void setPhoneStr(String phoneStr) {
        this.phoneStr = phoneStr; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public ZonedDateTime getFirstLoginStartTime() {
        return firstLoginStartTime;
    } 

    public void setFirstLoginStartTime(ZonedDateTime firstLoginStartTime) {
        this.firstLoginStartTime = firstLoginStartTime; 
    } 

    public ZonedDateTime getLastLoginStartTime() {
        return lastLoginStartTime;
    } 

    public void setLastLoginStartTime(ZonedDateTime lastLoginStartTime) {
        this.lastLoginStartTime = lastLoginStartTime; 
    } 

    public InsideUserTypeEnum getInsideUser() {
        return insideUser;
    } 

    public void setInsideUser(InsideUserTypeEnum insideUser) {
        this.insideUser = insideUser; 
    } 

    public ZonedDateTime getFirstLoginEndTime() {
        return firstLoginEndTime;
    } 

    public void setFirstLoginEndTime(ZonedDateTime firstLoginEndTime) {
        this.firstLoginEndTime = firstLoginEndTime; 
    } 

    public ZonedDateTime getLastLoginEndTime() {
        return lastLoginEndTime;
    } 

    public void setLastLoginEndTime(ZonedDateTime lastLoginEndTime) {
        this.lastLoginEndTime = lastLoginEndTime; 
    } 

}
