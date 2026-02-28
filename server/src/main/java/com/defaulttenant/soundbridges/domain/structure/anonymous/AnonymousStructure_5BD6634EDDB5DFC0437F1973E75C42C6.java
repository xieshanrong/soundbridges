package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5BD6634EDDB5DFC0437F1973E75C42C6 {

    public List<AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
