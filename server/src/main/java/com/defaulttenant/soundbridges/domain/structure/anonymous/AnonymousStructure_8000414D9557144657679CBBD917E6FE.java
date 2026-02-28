package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8000414D9557144657679CBBD917E6FE {

    public List<AnonymousStructure_D3C141F14DDB285E013F326A05141913> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_D3C141F14DDB285E013F326A05141913> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_D3C141F14DDB285E013F326A05141913> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
