package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A826EDE8B286A6BFA214E57D236F4588 {

    public List<AnonymousStructure_46AD55010541A3F74DAF15343A168E9E> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_46AD55010541A3F74DAF15343A168E9E> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_46AD55010541A3F74DAF15343A168E9E> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
