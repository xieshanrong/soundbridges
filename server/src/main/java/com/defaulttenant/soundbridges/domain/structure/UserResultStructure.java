package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.enumeration.InsideUserTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UserResultStructure {

    public String userId;

    public String phoneStr;

    public ZonedDateTime lastLoginTime;

    public ZonedDateTime firstLoginTime;

    public InsideUserTypeEnum insideUser = InsideUserTypeEnum.FIELD_0;

    public Long id;

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getPhoneStr() {
        return phoneStr;
    } 

    public void setPhoneStr(String phoneStr) {
        this.phoneStr = phoneStr; 
    } 

    public ZonedDateTime getLastLoginTime() {
        return lastLoginTime;
    } 

    public void setLastLoginTime(ZonedDateTime lastLoginTime) {
        this.lastLoginTime = lastLoginTime; 
    } 

    public ZonedDateTime getFirstLoginTime() {
        return firstLoginTime;
    } 

    public void setFirstLoginTime(ZonedDateTime firstLoginTime) {
        this.firstLoginTime = firstLoginTime; 
    } 

    public InsideUserTypeEnum getInsideUser() {
        return insideUser;
    } 

    public void setInsideUser(InsideUserTypeEnum insideUser) {
        this.insideUser = insideUser; 
    } 

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

}
