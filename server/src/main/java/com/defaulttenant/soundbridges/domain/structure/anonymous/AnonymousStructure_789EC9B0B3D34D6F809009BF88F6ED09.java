package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_789EC9B0B3D34D6F809009BF88F6ED09 {

    public List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
