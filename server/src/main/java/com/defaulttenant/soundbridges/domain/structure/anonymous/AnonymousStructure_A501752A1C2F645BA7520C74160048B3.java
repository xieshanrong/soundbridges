package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A501752A1C2F645BA7520C74160048B3 {

    public List<AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
