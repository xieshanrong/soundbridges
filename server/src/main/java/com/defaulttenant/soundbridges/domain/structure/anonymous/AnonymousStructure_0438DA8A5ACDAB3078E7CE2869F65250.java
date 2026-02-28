package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0438DA8A5ACDAB3078E7CE2869F65250 {

    public List<AnonymousStructure_76A071743072FD46E866EFAFF39BA716> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_76A071743072FD46E866EFAFF39BA716> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_76A071743072FD46E866EFAFF39BA716> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
