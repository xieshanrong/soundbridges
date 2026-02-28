package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7FC70F6D68CDC77B443117AA33B860FD {

    public List<AnonymousStructure_087C3D0F153420E25215125303ED26FB> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_087C3D0F153420E25215125303ED26FB> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_087C3D0F153420E25215125303ED26FB> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
