package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.FunctionIdConfigEntity; 
import java.time.ZonedDateTime; 

public class LoadFunctionIdConfigPageTableViewCo2CustomizeControllerDto {

    public FunctionIdConfigEntity filter;

    public ZonedDateTime createdStartTime;

    public ZonedDateTime createdEndTime;

    public Long size;

    public ZonedDateTime updatedStartTime;

    public ZonedDateTime updatedEndTime;

    public String sort;

    public Long page;

    public String order;

    public FunctionIdConfigEntity getFilter() {
        return filter;
    } 

    public void setFilter(FunctionIdConfigEntity filter) {
        this.filter = filter; 
    } 

    public ZonedDateTime getCreatedStartTime() {
        return createdStartTime;
    } 

    public void setCreatedStartTime(ZonedDateTime createdStartTime) {
        this.createdStartTime = createdStartTime; 
    } 

    public ZonedDateTime getCreatedEndTime() {
        return createdEndTime;
    } 

    public void setCreatedEndTime(ZonedDateTime createdEndTime) {
        this.createdEndTime = createdEndTime; 
    } 

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

    public ZonedDateTime getUpdatedStartTime() {
        return updatedStartTime;
    } 

    public void setUpdatedStartTime(ZonedDateTime updatedStartTime) {
        this.updatedStartTime = updatedStartTime; 
    } 

    public ZonedDateTime getUpdatedEndTime() {
        return updatedEndTime;
    } 

    public void setUpdatedEndTime(ZonedDateTime updatedEndTime) {
        this.updatedEndTime = updatedEndTime; 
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
