package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity; 
import com.defaulttenant.soundbridges.domain.structure.UserReqStructure; 

public class LoadUserManagementTableCustomizeControllerDto {

    public SoundBridgesLoginlogEntity filter;

    public Long size;

    public UserReqStructure userReq;

    public String sort;

    public Long page;

    public String order;

    public SoundBridgesLoginlogEntity getFilter() {
        return filter;
    } 

    public void setFilter(SoundBridgesLoginlogEntity filter) {
        this.filter = filter; 
    } 

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

    public UserReqStructure getUserReq() {
        return userReq;
    } 

    public void setUserReq(UserReqStructure userReq) {
        this.userReq = userReq; 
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
