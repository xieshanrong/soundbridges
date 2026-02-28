package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_04865DB76F4C146DF8C986F5B03F7DEB {

    public List<AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
