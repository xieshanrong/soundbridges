package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F300C0069035C5C8CE3D2A30E4F906CA {

    public List<AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
