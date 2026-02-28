package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_986713B39A4F12E15198385F1E7076A0 {

    public List<AnonymousStructure_B64BD634914AA4A9A5A1160167087986> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_B64BD634914AA4A9A5A1160167087986> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_B64BD634914AA4A9A5A1160167087986> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
