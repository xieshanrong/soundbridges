package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0 {

    public List<AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
