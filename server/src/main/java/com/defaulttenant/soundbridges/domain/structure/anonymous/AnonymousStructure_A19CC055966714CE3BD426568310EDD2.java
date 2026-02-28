package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.structure.LCAPGetPermissionResultStructure; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A19CC055966714CE3BD426568310EDD2 {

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
