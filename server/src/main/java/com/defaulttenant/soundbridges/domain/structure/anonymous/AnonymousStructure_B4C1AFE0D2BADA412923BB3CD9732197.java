package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B4C1AFE0D2BADA412923BB3CD9732197 {

    public List<AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
