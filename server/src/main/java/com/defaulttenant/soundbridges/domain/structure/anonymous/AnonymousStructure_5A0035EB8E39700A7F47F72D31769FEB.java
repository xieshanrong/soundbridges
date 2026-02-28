package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5A0035EB8E39700A7F47F72D31769FEB {

    public List<AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_9D129BD40911AE823B57E63CC466FAD8> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
