package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_001955AFCFE2B684C40D44F28A8F4228 {

    public List<AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
