package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0D481784FCAEE61959C070C0762DA0DA {

    public List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
