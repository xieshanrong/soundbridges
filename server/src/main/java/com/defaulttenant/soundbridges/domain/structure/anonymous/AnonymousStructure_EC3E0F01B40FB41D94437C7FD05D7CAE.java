package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_EC3E0F01B40FB41D94437C7FD05D7CAE {

    public List<AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
