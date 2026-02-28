package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_850F3A56D16AD65FADB10FF45A5FC165 {

    public List<AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
