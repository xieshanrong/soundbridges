package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.StatusEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_37BE97A4EC896BE61D5F7407773745B0 {

    public Long id;

    public ZonedDateTime createdTime;

    public ZonedDateTime updatedTime;

    public String phoneStr;

    public ZonedDateTime openTime;

    public StatusEnumEnum openStatusStr;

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

    public String getPhoneStr() {
        return phoneStr;
    } 

    public void setPhoneStr(String phoneStr) {
        this.phoneStr = phoneStr; 
    } 

    public ZonedDateTime getOpenTime() {
        return openTime;
    } 

    public void setOpenTime(ZonedDateTime openTime) {
        this.openTime = openTime; 
    } 

    public StatusEnumEnum getOpenStatusStr() {
        return openStatusStr;
    } 

    public void setOpenStatusStr(StatusEnumEnum openStatusStr) {
        this.openStatusStr = openStatusStr; 
    } 

}
