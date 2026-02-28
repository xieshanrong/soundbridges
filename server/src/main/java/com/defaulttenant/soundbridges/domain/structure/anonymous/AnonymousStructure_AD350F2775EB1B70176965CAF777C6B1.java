package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_AD350F2775EB1B70176965CAF777C6B1 {

    public List<AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_DD6B32E5553FB1E918BB5DD0B5162F2C> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
