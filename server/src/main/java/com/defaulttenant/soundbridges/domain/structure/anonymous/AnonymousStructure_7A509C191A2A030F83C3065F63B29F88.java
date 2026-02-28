package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.structure.LCAPGetUserResultStructure; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7A509C191A2A030F83C3065F63B29F88 {

    public List<LCAPGetUserResultStructure> list = new ArrayList<>();

    public Long total;

    public List<LCAPGetUserResultStructure> getList() {
        return list;
    } 

    public void setList(List<LCAPGetUserResultStructure> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
