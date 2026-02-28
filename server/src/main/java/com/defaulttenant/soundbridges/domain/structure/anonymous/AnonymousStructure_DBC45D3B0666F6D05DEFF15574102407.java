package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_DBC45D3B0666F6D05DEFF15574102407 {

    public List<AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
