package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.LCAPGetPermissionResultStructure; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C80044F52C20800A3A9EBD1CF1E9B893 {

    public List<LCAPGetPermissionResultStructure> list = new ArrayList<>();

    public Long total;

    public List<LCAPGetPermissionResultStructure> getList() {
        return list;
    } 

    public void setList(List<LCAPGetPermissionResultStructure> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
