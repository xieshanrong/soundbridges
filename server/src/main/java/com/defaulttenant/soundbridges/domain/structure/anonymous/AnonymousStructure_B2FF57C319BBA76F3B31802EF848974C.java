package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B2FF57C319BBA76F3B31802EF848974C {

    public List<AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_2EDB8F47DBF9D4C3CFE5C445D3963956> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
