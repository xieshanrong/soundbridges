package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_2F726B84E9965E9AEB1BF4A5F760AB82 {

    public List<AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
