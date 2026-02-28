package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A7FBDA2847D4897F4E7A0ED9C49FFA76 {

    public List<AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
