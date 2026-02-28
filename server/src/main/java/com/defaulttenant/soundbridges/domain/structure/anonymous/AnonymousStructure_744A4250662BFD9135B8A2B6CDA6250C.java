package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_744A4250662BFD9135B8A2B6CDA6250C {

    public List<AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
