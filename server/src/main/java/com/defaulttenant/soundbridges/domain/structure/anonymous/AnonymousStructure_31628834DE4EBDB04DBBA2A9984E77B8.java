package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_31628834DE4EBDB04DBBA2A9984E77B8 {

    public List<AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_949E08DFA54C5CE26C3FAF3667F451DD> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
