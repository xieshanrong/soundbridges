package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7C518649CE97B71DA58430D1971A2238 {

    public List<AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
