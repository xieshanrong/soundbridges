package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C74E3B81FA6282BC6C5E6C449AC33B37 {

    public Boolean asc;

    public String by;

    public Boolean getAsc() {
        return asc;
    } 

    public void setAsc(Boolean asc) {
        this.asc = asc; 
    } 

    public String getBy() {
        return by;
    } 

    public void setBy(String by) {
        this.by = by; 
    } 

}
