package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeControllerDto {

    public Long permissionId;

    public Long roleId;

    public Long getPermissionId() {
        return permissionId;
    } 

    public void setPermissionId(Long permissionId) {
        this.permissionId = permissionId; 
    } 

    public Long getRoleId() {
        return roleId;
    } 

    public void setRoleId(Long roleId) {
        this.roleId = roleId; 
    } 

}
