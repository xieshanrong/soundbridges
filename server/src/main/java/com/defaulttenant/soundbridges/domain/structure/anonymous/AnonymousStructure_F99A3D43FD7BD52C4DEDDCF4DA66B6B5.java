package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F99A3D43FD7BD52C4DEDDCF4DA66B6B5 {

    public List<AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
