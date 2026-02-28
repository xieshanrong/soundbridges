package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.InsideUserTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_4DE40A2D651D8303CBD36845F6E24D68 {

    public Long id;

    public String userId;

    public String phone;

    public String densePhone;

    public InsideUserTypeEnum insideUser;

    public ZonedDateTime lastLoginTime;

    public ZonedDateTime firstLoginTime;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public String getDensePhone() {
        return densePhone;
    } 

    public void setDensePhone(String densePhone) {
        this.densePhone = densePhone; 
    } 

    public InsideUserTypeEnum getInsideUser() {
        return insideUser;
    } 

    public void setInsideUser(InsideUserTypeEnum insideUser) {
        this.insideUser = insideUser; 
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

}
