package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.SmsSendRecordEntity; 
import java.time.ZonedDateTime; 

public class ExportSmsSendRecordCustomizeControllerDto {

    public SmsSendRecordEntity filter;

    public ZonedDateTime startTime;

    public ZonedDateTime endTime;

    public SmsSendRecordEntity getFilter() {
        return filter;
    } 

    public void setFilter(SmsSendRecordEntity filter) {
        this.filter = filter; 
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
