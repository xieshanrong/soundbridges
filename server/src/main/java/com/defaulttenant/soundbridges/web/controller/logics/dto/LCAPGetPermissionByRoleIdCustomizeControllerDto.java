package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class LCAPGetPermissionByRoleIdCustomizeControllerDto {

    public Long size;

    public Long roleId;

    public Long page;

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

    public Long getRoleId() {
        return roleId;
    } 

    public void setRoleId(Long roleId) {
        this.roleId = roleId; 
    } 

    public Long getPage() {
        return page;
    } 

    public void setPage(Long page) {
        this.page = page; 
    } 

}
