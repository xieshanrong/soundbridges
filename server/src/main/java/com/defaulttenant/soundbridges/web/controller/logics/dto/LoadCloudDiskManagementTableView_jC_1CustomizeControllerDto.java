package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 

public class LoadCloudDiskManagementTableView_jC_1CustomizeControllerDto {

    public CloudDiskRecordEntity filter;

    public Long size;

    public String ph;

    public String sort;

    public Long page;

    public String order;

    public CloudDiskRecordEntity getFilter() {
        return filter;
    } 

    public void setFilter(CloudDiskRecordEntity filter) {
        this.filter = filter; 
    } 

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

    public String getPh() {
        return ph;
    } 

    public void setPh(String ph) {
        this.ph = ph; 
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
