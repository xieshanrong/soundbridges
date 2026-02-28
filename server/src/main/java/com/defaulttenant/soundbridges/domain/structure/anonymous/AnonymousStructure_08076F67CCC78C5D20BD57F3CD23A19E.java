package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_08076F67CCC78C5D20BD57F3CD23A19E {

    public List<AnonymousStructure_671418A7006112B0C46D670B76F7DF4B> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_671418A7006112B0C46D670B76F7DF4B> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_671418A7006112B0C46D670B76F7DF4B> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
