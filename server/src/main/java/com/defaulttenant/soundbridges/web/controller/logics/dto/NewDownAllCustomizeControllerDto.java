package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import java.time.ZonedDateTime; 

public class NewDownAllCustomizeControllerDto {

    public String phone;

    public ZonedDateTime startTime;

    public ZonedDateTime endTime;

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public ZonedDateTime getStartTime() {
        return startTime;
    } 

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime; 
    } 

    public ZonedDateTime getEndTime() {
        return endTime;
    } 

    public void setEndTime(ZonedDateTime endTime) {
        this.endTime = endTime; 
    } 

}
