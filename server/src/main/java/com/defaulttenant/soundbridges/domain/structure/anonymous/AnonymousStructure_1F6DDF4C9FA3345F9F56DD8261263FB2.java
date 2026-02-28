package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1F6DDF4C9FA3345F9F56DD8261263FB2 {

    public List<AnonymousStructure_5297D3E0DEB09EB344F264F952300A85> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_5297D3E0DEB09EB344F264F952300A85> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_5297D3E0DEB09EB344F264F952300A85> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
