package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_4CE4A75C00CD57D1FFC5E3C3FEA02431 {

    public List<AnonymousStructure_DB11DB070E59CA3CF50863F28883D060> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_DB11DB070E59CA3CF50863F28883D060> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_DB11DB070E59CA3CF50863F28883D060> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
