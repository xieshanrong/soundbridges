package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0F5DF2C760DC8A55F7FD81DF00112275 {

    public List<AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
