package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_D59B8347B77B181599B45DD94E17F5F0 {

    public List<AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
