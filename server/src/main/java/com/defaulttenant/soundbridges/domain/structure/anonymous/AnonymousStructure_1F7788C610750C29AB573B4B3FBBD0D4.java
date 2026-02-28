package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1F7788C610750C29AB573B4B3FBBD0D4 {

    public List<AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
