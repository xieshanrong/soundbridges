package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_11D41AC9F109E288F56A994747CB1159 {

    public List<AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
