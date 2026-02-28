package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E {

    public List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
