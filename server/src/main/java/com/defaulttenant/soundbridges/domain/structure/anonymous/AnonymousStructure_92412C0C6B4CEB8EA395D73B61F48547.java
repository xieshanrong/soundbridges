package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_92412C0C6B4CEB8EA395D73B61F48547 {

    public Boolean asc;

    public ZonedDateTime by;

    public Boolean getAsc() {
        return asc;
    } 

    public void setAsc(Boolean asc) {
        this.asc = asc; 
    } 

    public ZonedDateTime getBy() {
        return by;
    } 

    public void setBy(ZonedDateTime by) {
        this.by = by; 
    } 

}
