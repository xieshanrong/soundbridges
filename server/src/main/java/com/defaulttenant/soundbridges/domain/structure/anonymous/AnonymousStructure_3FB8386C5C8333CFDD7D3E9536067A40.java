package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_3FB8386C5C8333CFDD7D3E9536067A40 {

    public Long id;

    public ZonedDateTime createdTime;

    public ZonedDateTime updatedTime;

    public String userId;

    public Long roleId;

    public String source;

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

    public Long getRoleId() {
        return roleId;
    } 

    public void setRoleId(Long roleId) {
        this.roleId = roleId; 
    } 

    public String getSource() {
        return source;
    } 

    public void setSource(String source) {
        this.source = source; 
    } 

}
