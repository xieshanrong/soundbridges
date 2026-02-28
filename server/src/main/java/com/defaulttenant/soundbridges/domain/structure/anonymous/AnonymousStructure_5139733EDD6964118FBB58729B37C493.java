package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5139733EDD6964118FBB58729B37C493 {

    public List<AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
