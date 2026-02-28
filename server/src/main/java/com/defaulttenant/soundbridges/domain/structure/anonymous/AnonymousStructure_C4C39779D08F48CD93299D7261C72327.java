package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C4C39779D08F48CD93299D7261C72327 {

    public List<AnonymousStructure_F3238B9725B99D9196B36BC500B51881> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_F3238B9725B99D9196B36BC500B51881> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_F3238B9725B99D9196B36BC500B51881> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
