package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_67358E82FED7C115B0C4CFF5066267F3 {

    public List<AnonymousStructure_15666B645C786AEF0F6313CBBA53889B> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_15666B645C786AEF0F6313CBBA53889B> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_15666B645C786AEF0F6313CBBA53889B> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
