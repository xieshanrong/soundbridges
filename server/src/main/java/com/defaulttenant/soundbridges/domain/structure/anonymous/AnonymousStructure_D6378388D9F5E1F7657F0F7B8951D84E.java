package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_D6378388D9F5E1F7657F0F7B8951D84E {

    public List<AnonymousStructure_003DD2C861094519784E497195EE1E2A> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_003DD2C861094519784E497195EE1E2A> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_003DD2C861094519784E497195EE1E2A> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
