package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 

public class LoadUserModelTableView_jC_1CustomizeControllerDto {

    public LCAPUser filter;

    public Long size;

    public String modelId;

    public String sort;

    public Long page;

    public String order;

    public LCAPUser getFilter() {
        return filter;
    } 

    public void setFilter(LCAPUser filter) {
        this.filter = filter; 
    } 

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

    public String getModelId() {
        return modelId;
    } 

    public void setModelId(String modelId) {
        this.modelId = modelId; 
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
