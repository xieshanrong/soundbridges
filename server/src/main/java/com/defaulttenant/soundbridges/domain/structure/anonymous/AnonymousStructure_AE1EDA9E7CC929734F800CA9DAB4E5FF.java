package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.QuickCateContentEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF {

    public QuickCateContentEntity quickCateContent;

    public QuickCateContentEntity getQuickCateContent() {
        return quickCateContent;
    } 

    public void setQuickCateContent(QuickCateContentEntity quickCateContent) {
        this.quickCateContent = quickCateContent; 
    } 

}
