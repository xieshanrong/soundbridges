package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_E296D143EE7A388DEB8B1A6E9889EEA8 {

    public List<AnonymousStructure_649E948143876FEB26A5B8037A29C7CB> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_649E948143876FEB26A5B8037A29C7CB> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_649E948143876FEB26A5B8037A29C7CB> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
