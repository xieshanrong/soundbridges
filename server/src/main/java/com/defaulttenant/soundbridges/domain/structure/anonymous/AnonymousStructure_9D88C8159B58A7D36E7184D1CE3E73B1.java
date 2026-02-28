package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_9D88C8159B58A7D36E7184D1CE3E73B1 {

    public Long id;

    public ZonedDateTime createdTime;

    public String userId;

    public ZonedDateTime registerTime;

    public ZonedDateTime cancelTime;

    public String cancelSource;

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

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public ZonedDateTime getRegisterTime() {
        return registerTime;
    } 

    public void setRegisterTime(ZonedDateTime registerTime) {
        this.registerTime = registerTime; 
    } 

    public ZonedDateTime getCancelTime() {
        return cancelTime;
    } 

    public void setCancelTime(ZonedDateTime cancelTime) {
        this.cancelTime = cancelTime; 
    } 

    public String getCancelSource() {
        return cancelSource;
    } 

    public void setCancelSource(String cancelSource) {
        this.cancelSource = cancelSource; 
    } 

}
