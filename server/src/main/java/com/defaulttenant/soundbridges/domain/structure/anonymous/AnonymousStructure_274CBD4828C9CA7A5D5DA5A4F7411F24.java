package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_274CBD4828C9CA7A5D5DA5A4F7411F24 {

    public List<AnonymousStructure_793EABBAF3E3073D6A1616649B174E9C> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_793EABBAF3E3073D6A1616649B174E9C> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_793EABBAF3E3073D6A1616649B174E9C> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
