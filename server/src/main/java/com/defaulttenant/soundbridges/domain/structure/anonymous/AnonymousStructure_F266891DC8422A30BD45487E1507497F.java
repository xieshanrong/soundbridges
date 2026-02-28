package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F266891DC8422A30BD45487E1507497F {

    public List<AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_217A671A150E03D85E2143DBF7B3F3F3> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
