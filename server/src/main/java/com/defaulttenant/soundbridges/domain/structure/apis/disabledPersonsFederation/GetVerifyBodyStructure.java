package com.defaulttenant.soundbridges.domain.structure.apis.disabledPersonsFederation; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GetVerifyBodyStructure {

    public String name;

    public String id_number;

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public String getId_number() {
        return id_number;
    } 

    public void setId_number(String id_number) {
        this.id_number = id_number; 
    } 

}
