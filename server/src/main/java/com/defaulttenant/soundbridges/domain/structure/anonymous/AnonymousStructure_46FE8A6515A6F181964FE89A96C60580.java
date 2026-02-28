package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_46FE8A6515A6F181964FE89A96C60580 {

    public List<AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
