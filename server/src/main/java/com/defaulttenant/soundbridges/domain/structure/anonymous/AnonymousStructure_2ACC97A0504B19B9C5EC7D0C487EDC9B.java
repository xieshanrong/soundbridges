package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_2ACC97A0504B19B9C5EC7D0C487EDC9B {

    public List<AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_DDE05B17E496EE9BB93FEFC3B2FA328E> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
