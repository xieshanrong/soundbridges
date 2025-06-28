package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6CFAD846475378B02037B3764B4FB611 {

    public List<AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
