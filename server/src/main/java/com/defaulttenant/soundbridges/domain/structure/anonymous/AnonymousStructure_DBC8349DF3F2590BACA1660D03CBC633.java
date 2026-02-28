package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_DBC8349DF3F2590BACA1660D03CBC633 {

    public List<AnonymousStructure_6CACD5355A1D182591C8B4B78879C230> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_6CACD5355A1D182591C8B4B78879C230> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_6CACD5355A1D182591C8B4B78879C230> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
