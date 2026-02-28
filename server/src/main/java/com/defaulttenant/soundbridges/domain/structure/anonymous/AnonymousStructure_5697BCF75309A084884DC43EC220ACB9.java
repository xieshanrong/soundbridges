package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5697BCF75309A084884DC43EC220ACB9 {

    public List<AnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
