package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.domain.entities.LCAPPermission; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class LCAPGetPermissionResultStructure {

    @Label("权限")
    public LCAPPermission permission;

    @Label("权限对应角色")
    public List<LCAPRole> roleList = new ArrayList<>();

    public LCAPPermission getPermission() {
        return permission;
    } 

    public void setPermission(LCAPPermission permission) {
        this.permission = permission; 
    } 

    public List<LCAPRole> getRoleList() {
        return roleList;
    } 

    public void setRoleList(List<LCAPRole> roleList) {
        this.roleList = roleList; 
    } 

}
