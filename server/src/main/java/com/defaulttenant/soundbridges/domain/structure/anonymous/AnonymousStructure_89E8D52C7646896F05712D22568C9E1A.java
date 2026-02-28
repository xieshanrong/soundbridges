package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_89E8D52C7646896F05712D22568C9E1A {

    public List<AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
