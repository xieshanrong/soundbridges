package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_62850D0C9665C27EE080B4D12EFA7FE0 {

    public List<AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
