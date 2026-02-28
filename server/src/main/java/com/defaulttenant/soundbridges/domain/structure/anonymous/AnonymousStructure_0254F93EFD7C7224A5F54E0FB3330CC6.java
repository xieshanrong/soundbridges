package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0254F93EFD7C7224A5F54E0FB3330CC6 {

    public List<AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
