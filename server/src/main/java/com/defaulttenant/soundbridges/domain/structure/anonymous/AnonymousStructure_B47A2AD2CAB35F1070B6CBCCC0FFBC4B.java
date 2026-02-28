package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B47A2AD2CAB35F1070B6CBCCC0FFBC4B {

    public List<AnonymousStructure_855F2DE2E247981BC4E40EC484578318> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_855F2DE2E247981BC4E40EC484578318> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_855F2DE2E247981BC4E40EC484578318> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
