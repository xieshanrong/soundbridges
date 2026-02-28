package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1D0DC2D907E92A21BCAF55F916435398 {

    public List<AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_21F562AD3D004ACD4863B219F4F403C8> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
