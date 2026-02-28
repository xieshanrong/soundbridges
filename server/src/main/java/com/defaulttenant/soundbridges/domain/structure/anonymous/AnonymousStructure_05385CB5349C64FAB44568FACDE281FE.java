package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_05385CB5349C64FAB44568FACDE281FE {

    public List<AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
