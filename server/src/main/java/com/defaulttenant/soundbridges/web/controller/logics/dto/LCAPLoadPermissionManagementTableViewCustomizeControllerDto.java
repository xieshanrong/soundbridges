package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.LCAPPermission; 

public class LCAPLoadPermissionManagementTableViewCustomizeControllerDto {

    public LCAPPermission filter;

    public Long size;

    public Long page;

    public LCAPPermission getFilter() {
        return filter;
    } 

    public void setFilter(LCAPPermission filter) {
        this.filter = filter; 
    } 

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

    public Long getPage() {
        return page;
    } 

    public void setPage(Long page) {
        this.page = page; 
    } 

}
