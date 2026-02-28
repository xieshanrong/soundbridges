package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_4FB1C550F4EB79CD4253C3FD98EFE309 {

    public List<AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
