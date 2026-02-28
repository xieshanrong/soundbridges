package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import java.time.ZonedDateTime; 

public class LoadSoundBridgesTempTokenTableViewCo1CustomizeControllerDto {

    public SoundBridgesTempTokenEntity filter;

    public Long size;

    public ZonedDateTime startTime;

    public ZonedDateTime endTime;

    public String sort;

    public Long page;

    public String order;

    public SoundBridgesTempTokenEntity getFilter() {
        return filter;
    } 

    public void setFilter(SoundBridgesTempTokenEntity filter) {
        this.filter = filter; 
    } 

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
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
