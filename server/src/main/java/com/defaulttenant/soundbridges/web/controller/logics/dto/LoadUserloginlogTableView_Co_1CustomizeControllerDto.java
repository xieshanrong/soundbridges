package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity; 
import java.time.ZonedDateTime; 

public class LoadUserloginlogTableView_Co_1CustomizeControllerDto {

    public SoundBridgesLoginlogEntity filter;

    public ZonedDateTime statime;

    public Long size;

    public ZonedDateTime endtime;

    public String sort;

    public Long page;

    public String order;

    public SoundBridgesLoginlogEntity getFilter() {
        return filter;
    } 

    public void setFilter(SoundBridgesLoginlogEntity filter) {
        this.filter = filter; 
    } 

    public ZonedDateTime getStatime() {
        return statime;
    } 

    public void setStatime(ZonedDateTime statime) {
        this.statime = statime; 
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
