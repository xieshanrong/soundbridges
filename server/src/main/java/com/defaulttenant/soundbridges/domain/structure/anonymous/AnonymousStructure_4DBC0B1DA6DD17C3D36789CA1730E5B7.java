package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_4DBC0B1DA6DD17C3D36789CA1730E5B7 {

    public List<AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
