package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_22A5CD04CAA025E4E89B1C2D21AE0E65 {

    public List<AnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
