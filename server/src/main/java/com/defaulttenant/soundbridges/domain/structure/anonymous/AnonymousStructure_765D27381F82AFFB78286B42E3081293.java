package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_765D27381F82AFFB78286B42E3081293 {

    public List<AnonymousStructure_86D01A496516582F6D2FA6095787E8B4> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_86D01A496516582F6D2FA6095787E8B4> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_86D01A496516582F6D2FA6095787E8B4> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
