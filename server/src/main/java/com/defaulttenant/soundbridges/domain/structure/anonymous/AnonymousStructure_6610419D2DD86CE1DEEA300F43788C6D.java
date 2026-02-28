package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.QuickCateEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D {

    public QuickCateEntity quickCate;

    public QuickCateEntity getQuickCate() {
        return quickCate;
    } 

    public void setQuickCate(QuickCateEntity quickCate) {
        this.quickCate = quickCate; 
    } 

}
