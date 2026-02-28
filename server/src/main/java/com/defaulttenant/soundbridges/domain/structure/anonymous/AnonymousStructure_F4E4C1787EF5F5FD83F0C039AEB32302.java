package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F4E4C1787EF5F5FD83F0C039AEB32302 {

    public List<AnonymousStructure_581F4B07E48163B810A540AA11794EA5> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_581F4B07E48163B810A540AA11794EA5> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_581F4B07E48163B810A540AA11794EA5> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
