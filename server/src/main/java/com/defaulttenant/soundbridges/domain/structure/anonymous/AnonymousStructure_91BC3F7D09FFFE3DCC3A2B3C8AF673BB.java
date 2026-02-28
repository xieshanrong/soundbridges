package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_91BC3F7D09FFFE3DCC3A2B3C8AF673BB {

    public List<AnonymousStructure_E92A14D0F246450D62B05758F4982B75> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_E92A14D0F246450D62B05758F4982B75> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_E92A14D0F246450D62B05758F4982B75> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
