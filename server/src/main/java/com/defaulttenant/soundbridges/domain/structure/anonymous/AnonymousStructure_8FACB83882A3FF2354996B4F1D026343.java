package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8FACB83882A3FF2354996B4F1D026343 {

    public List<AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
