package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class RoleInfoDataStructure {

    public Long id;

    public String uuid;

    public String roleName;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getUuid() {
        return uuid;
    } 

    public void setUuid(String uuid) {
        this.uuid = uuid; 
    } 

    public String getRoleName() {
        return roleName;
    } 

    public void setRoleName(String roleName) {
        this.roleName = roleName; 
    } 

}
