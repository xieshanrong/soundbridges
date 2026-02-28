package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_229BBBAF8D02D359C8478E7416ACCEA4 {

    public List<AnonymousStructure_1392EE34756A65CE34E6937EC6676E39> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_1392EE34756A65CE34E6937EC6676E39> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_1392EE34756A65CE34E6937EC6676E39> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
