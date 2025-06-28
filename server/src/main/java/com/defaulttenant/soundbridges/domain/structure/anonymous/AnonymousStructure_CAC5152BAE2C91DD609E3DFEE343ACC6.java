package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_CAC5152BAE2C91DD609E3DFEE343ACC6 {

    public List<AnonymousStructure_70791B893F53C2EFB9E501591763B020> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_70791B893F53C2EFB9E501591763B020> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_70791B893F53C2EFB9E501591763B020> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
