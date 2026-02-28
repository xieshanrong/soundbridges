package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_D3E69A5D81C195D5F8D3D3C37C903F83 {

    public List<AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
