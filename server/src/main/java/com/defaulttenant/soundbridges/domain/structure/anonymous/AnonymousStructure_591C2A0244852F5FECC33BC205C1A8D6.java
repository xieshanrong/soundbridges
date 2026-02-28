package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_591C2A0244852F5FECC33BC205C1A8D6 {

    public List<AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
