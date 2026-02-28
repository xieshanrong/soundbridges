package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5ED971AD08AC4731B9915137F8CA5999 {

    public List<AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
