package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.MessageTokenEntity; 

public class LoadMesTokenManageTableViewCo1CustomizeControllerDto {

    public MessageTokenEntity filter;

    public Long size;

    public String sort;

    public Long page;

    public String order;

    public MessageTokenEntity getFilter() {
        return filter;
    } 

    public void setFilter(MessageTokenEntity filter) {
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
