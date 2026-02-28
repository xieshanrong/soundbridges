package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.structure.VideoParamStructure; 

public class LoadVideoManagementTableView_1CustomizeControllerDto {

    public VideoParamStructure filter;

    public Long size;

    public String sort;

    public Long page;

    public String order;

    public VideoParamStructure getFilter() {
        return filter;
    } 

    public void setFilter(VideoParamStructure filter) {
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
