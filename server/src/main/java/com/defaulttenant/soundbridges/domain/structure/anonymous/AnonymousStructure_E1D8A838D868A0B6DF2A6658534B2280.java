package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.UserStatusEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_E1D8A838D868A0B6DF2A6658534B2280 {

    public String userId;

    public ZonedDateTime createdTime;

    public Long id;

    public String phone;

    public UserStatusEnumEnum status;

    public String densePhone;

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public ZonedDateTime getCreatedTime() {
        return createdTime;
    } 

    public void setCreatedTime(ZonedDateTime createdTime) {
        this.createdTime = createdTime; 
    } 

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

    public UserStatusEnumEnum getStatus() {
        return status;
    } 

    public void setStatus(UserStatusEnumEnum status) {
        this.status = status; 
    } 

    public String getDensePhone() {
        return densePhone;
    } 

    public void setDensePhone(String densePhone) {
        this.densePhone = densePhone; 
    } 

}
