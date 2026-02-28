package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_54CB504C0867004E07C5D028C0BF1C59 {

    public List<AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
