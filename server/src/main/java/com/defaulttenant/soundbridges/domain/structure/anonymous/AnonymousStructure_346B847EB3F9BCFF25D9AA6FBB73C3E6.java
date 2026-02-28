package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_346B847EB3F9BCFF25D9AA6FBB73C3E6 {

    public List<AnonymousStructure_482F97A943F24B2926689AD6BE14797A> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_482F97A943F24B2926689AD6BE14797A> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_482F97A943F24B2926689AD6BE14797A> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
