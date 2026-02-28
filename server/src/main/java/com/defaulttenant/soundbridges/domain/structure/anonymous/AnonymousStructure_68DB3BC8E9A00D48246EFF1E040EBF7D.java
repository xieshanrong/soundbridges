package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_68DB3BC8E9A00D48246EFF1E040EBF7D {

    public String phone;

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

}
