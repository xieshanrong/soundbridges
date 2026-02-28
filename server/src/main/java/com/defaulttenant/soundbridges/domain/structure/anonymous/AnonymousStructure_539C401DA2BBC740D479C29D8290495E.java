package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_539C401DA2BBC740D479C29D8290495E {

    public List<AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
