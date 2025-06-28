package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7810753B6C04C51A01BBBA7CCB6D68AE {

    public List<AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
