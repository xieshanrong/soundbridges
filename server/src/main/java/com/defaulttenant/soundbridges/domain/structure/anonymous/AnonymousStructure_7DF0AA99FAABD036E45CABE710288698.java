package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7DF0AA99FAABD036E45CABE710288698 {

    public List<AnonymousStructure_561448624BFD232B06AC08323D0C5E2B> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_561448624BFD232B06AC08323D0C5E2B> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_561448624BFD232B06AC08323D0C5E2B> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
