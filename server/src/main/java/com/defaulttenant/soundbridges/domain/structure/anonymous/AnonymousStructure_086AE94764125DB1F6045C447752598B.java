package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_086AE94764125DB1F6045C447752598B {

    public List<AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
