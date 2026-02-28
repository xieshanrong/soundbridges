package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesActionRecordsEntity; 
import java.time.ZonedDateTime; 

public class LoadUserOperationLogPageTableView_Co_1CustomizeControllerDto {

    public SoundBridgesActionRecordsEntity filter;

    public ZonedDateTime statime;

    public String phoneStr;

    public Long size;

    public ZonedDateTime endtime;

    public String sort;

    public Long page;

    public String order;

    public SoundBridgesActionRecordsEntity getFilter() {
        return filter;
    } 

    public void setFilter(SoundBridgesActionRecordsEntity filter) {
        this.filter = filter; 
    } 

    public ZonedDateTime getStatime() {
        return statime;
    } 

    public void setStatime(ZonedDateTime statime) {
        this.statime = statime; 
    } 

    public String getPhoneStr() {
        return phoneStr;
    } 

    public void setPhoneStr(String phoneStr) {
        this.phoneStr = phoneStr; 
    } 

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

    public ZonedDateTime getEndtime() {
        return endtime;
    } 

    public void setEndtime(ZonedDateTime endtime) {
        this.endtime = endtime; 
    } 

    public String getSort() {
        return sort;
    } 

    public void setSort(String sort) {
        this.sort = sort; 
    } 

    public Long getPage() {
        return page;
    } 

    public void setPage(Long page) {
        this.page = page; 
    } 

    public String getOrder() {
        return order;
    } 

    public void setOrder(String order) {
        this.order = order; 
    } 

}
