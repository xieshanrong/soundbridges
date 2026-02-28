package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 

public class LoadAddContentTableView_1CustomizeControllerDto {

    public MaterialDetailEntity filter;

    public Long size;

    public String sort;

    public Long page;

    public MaterTypeEnum category;

    public String uerId;

    public String order;

    public MaterialDetailEntity getFilter() {
        return filter;
    } 

    public void setFilter(MaterialDetailEntity filter) {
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

    public MaterTypeEnum getCategory() {
        return category;
    } 

    public void setCategory(MaterTypeEnum category) {
        this.category = category; 
    } 

    public String getUerId() {
        return uerId;
    } 

    public void setUerId(String uerId) {
        this.uerId = uerId; 
    } 

    public String getOrder() {
        return order;
    } 

    public void setOrder(String order) {
        this.order = order; 
    } 

}
