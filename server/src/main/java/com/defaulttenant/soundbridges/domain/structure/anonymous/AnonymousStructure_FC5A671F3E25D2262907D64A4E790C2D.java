package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.UserStatusEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_FC5A671F3E25D2262907D64A4E790C2D {

    public String userId;

    public UserStatusEnumEnum status;

    public String densePhone;

    public Long id;

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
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

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

}
