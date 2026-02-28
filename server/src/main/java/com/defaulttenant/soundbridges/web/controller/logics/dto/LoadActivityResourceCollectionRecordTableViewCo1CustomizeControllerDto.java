package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.ActivityResourceCollectionRecordEntity; 
import java.time.ZonedDateTime; 

public class LoadActivityResourceCollectionRecordTableViewCo1CustomizeControllerDto {

    public ActivityResourceCollectionRecordEntity filter;

    public ZonedDateTime EndTime;

    public Long size;

    public ZonedDateTime StartTime;

    public String sort;

    public Long page;

    public String order;

    public ActivityResourceCollectionRecordEntity getFilter() {
        return filter;
    } 

    public void setFilter(ActivityResourceCollectionRecordEntity filter) {
        this.filter = filter; 
    } 

    public ZonedDateTime getEndTime() {
        return EndTime;
    } 

    public void setEndTime(ZonedDateTime EndTime) {
        this.EndTime = EndTime; 
    } 

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

    public ZonedDateTime getStartTime() {
        return StartTime;
    } 

    public void setStartTime(ZonedDateTime StartTime) {
        this.StartTime = StartTime; 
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
