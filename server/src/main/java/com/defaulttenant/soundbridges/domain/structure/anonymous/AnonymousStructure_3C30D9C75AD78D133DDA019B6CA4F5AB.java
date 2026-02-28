package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_3C30D9C75AD78D133DDA019B6CA4F5AB {

    public List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
