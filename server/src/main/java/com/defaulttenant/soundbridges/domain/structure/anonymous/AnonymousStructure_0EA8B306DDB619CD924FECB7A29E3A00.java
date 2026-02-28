package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0EA8B306DDB619CD924FECB7A29E3A00 {

    public List<AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
