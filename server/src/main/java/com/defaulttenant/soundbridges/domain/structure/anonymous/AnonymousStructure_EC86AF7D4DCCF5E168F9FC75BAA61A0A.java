package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.QuickCateContentEntity; 
import com.defaulttenant.soundbridges.domain.entities.QuickCateEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A {

    public QuickCateContentEntity quickCateContent;

    public QuickCateEntity quickCate;

    public QuickCateContentEntity getQuickCateContent() {
        return quickCateContent;
    } 

    public void setQuickCateContent(QuickCateContentEntity quickCateContent) {
        this.quickCateContent = quickCateContent; 
    } 

    public QuickCateEntity getQuickCate() {
        return quickCate;
    } 

    public void setQuickCate(QuickCateEntity quickCate) {
        this.quickCate = quickCate; 
    } 

}
