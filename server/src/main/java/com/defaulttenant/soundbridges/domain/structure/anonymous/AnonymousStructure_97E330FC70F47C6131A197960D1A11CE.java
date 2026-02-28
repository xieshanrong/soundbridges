package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_97E330FC70F47C6131A197960D1A11CE {

    public List<AnonymousStructure_4DE40A2D651D8303CBD36845F6E24D68> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_4DE40A2D651D8303CBD36845F6E24D68> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_4DE40A2D651D8303CBD36845F6E24D68> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
