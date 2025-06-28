package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B0D886A84044E6C452D87B1EA269B3E1 {

    public List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
