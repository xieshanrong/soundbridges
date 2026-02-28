package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_68CAEE8385EC930A8766802A83849DCC {

    public List<AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
