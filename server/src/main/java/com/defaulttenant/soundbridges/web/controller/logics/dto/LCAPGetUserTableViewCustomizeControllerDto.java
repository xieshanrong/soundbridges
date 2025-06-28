package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 

public class LCAPGetUserTableViewCustomizeControllerDto {

    public LCAPUser filter;

    public Long size;

    public Long page;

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

    public Long getPage() {
        return page;
    } 

    public void setPage(Long page) {
        this.page = page; 
    } 

}
