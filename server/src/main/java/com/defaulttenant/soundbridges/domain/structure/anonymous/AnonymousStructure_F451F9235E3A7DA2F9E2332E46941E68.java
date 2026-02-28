package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F451F9235E3A7DA2F9E2332E46941E68 {

    public List<AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
