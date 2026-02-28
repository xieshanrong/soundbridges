package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_2F707D3FBE234440A3D2E2631E1E6655 {

    public List<AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
