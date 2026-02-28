package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8FCC06F8D48293683F65147AB7BA31F4 {

    public List<AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
