package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_D222889E3F32FC226A8454F89AD2BFF2 {

    public List<AnonymousStructure_310432043DFE8BC77AECF00797773AB6> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_310432043DFE8BC77AECF00797773AB6> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_310432043DFE8BC77AECF00797773AB6> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
