package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.MiddleCallRecordsEntity; 

public class GetMiddleStatisticsDetailCustomizeControllerDto {

    public MiddleCallRecordsEntity fiter;

    public MiddleCallRecordsEntity getFiter() {
        return fiter;
    } 

    public void setFiter(MiddleCallRecordsEntity fiter) {
        this.fiter = fiter; 
    } 

}
