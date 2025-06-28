package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import java.util.List; 

public class LCAPLoadAddRoleUserTableViewCustomizeControllerDto {

    public Long roleId;

    public List<String> userIds;

    public Long getRoleId() {
        return roleId;
    } 

    public void setRoleId(Long roleId) {
        this.roleId = roleId; 
    } 

    public List<String> getUserIds() {
        return userIds;
    } 

    public void setUserIds(List<String> userIds) {
        this.userIds = userIds; 
    } 

}
