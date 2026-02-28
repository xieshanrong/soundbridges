package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F415A91C313274E66CD7DC26C87A35C3 {

    public List<AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
