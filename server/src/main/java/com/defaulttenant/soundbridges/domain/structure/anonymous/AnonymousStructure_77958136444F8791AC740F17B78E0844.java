package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_77958136444F8791AC740F17B78E0844 {

    public List<AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
