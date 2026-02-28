package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B5D19BC3EC66A93E51CA2328B3A4E81D {

    public Boolean asc;

    public Long by;

    public Boolean getAsc() {
        return asc;
    } 

    public void setAsc(Boolean asc) {
        this.asc = asc; 
    } 

    public Long getBy() {
        return by;
    } 

    public void setBy(Long by) {
        this.by = by; 
    } 

}
