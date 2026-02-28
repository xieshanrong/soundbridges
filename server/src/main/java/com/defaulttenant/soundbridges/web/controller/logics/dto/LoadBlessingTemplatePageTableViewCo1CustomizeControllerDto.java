package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.BlessingTemplateEntity; 

public class LoadBlessingTemplatePageTableViewCo1CustomizeControllerDto {

    public BlessingTemplateEntity filter;

    public Long size;

    public String sort;

    public Long page;

    public String order;

    public BlessingTemplateEntity getFilter() {
        return filter;
    } 

    public void setFilter(BlessingTemplateEntity filter) {
        this.filter = filter; 
    } 

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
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
