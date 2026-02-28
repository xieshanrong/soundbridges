package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B7816611A8AF5D0782FE0033934876F2 {

    public List<AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
