package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_869DCF63AE9DA184A3B21B178DB2158F {

    public List<AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
