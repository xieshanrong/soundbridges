package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_FF5C282E4B6CB3FA92DB2AFC17C43083 {

    public String items;

    public String getItems() {
        return items;
    } 

    public void setItems(String items) {
        this.items = items; 
    } 

}
