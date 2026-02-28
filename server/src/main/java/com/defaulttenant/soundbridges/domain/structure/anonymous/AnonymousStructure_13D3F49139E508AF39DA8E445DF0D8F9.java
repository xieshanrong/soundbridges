package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.UserSourceEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.UserStatusEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_13D3F49139E508AF39DA8E445DF0D8F9 {

    public Long id;

    public ZonedDateTime createdTime;

    public ZonedDateTime updatedTime;

    public String userId;

    public String userName;

    public String phone;

    public UserStatusEnumEnum status;

    public UserSourceEnumEnum source;

    public String densePhone;

    public String openid;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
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

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getUserName() {
        return userName;
    } 

    public void setUserName(String userName) {
        this.userName = userName; 
    } 

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public UserStatusEnumEnum getStatus() {
        return status;
    } 

    public void setStatus(UserStatusEnumEnum status) {
        this.status = status; 
    } 

    public UserSourceEnumEnum getSource() {
        return source;
    } 

    public void setSource(UserSourceEnumEnum source) {
        this.source = source; 
    } 

    public String getDensePhone() {
        return densePhone;
    } 

    public void setDensePhone(String densePhone) {
        this.densePhone = densePhone; 
    } 

    public String getOpenid() {
        return openid;
    } 

    public void setOpenid(String openid) {
        this.openid = openid; 
    } 

}
