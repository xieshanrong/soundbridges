package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_72EA901A2605EDF881CF53AA4DD7B3D8 {

    public List<AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
