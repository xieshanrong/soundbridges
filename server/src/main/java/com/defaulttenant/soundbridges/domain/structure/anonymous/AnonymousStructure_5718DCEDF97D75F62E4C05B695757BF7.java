package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5718DCEDF97D75F62E4C05B695757BF7 {

    public List<AnonymousStructure_91DDAE98405A8AC0139A689F9958421E> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_91DDAE98405A8AC0139A689F9958421E> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_91DDAE98405A8AC0139A689F9958421E> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
