package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3 {

    public AnonymousStructure_68C74924E5F49B01D92AAC69819A3E08 quickCateContent;

    public AnonymousStructure_68C74924E5F49B01D92AAC69819A3E08 getQuickCateContent() {
        return quickCateContent;
    } 

    public void setQuickCateContent(AnonymousStructure_68C74924E5F49B01D92AAC69819A3E08 quickCateContent) {
        this.quickCateContent = quickCateContent; 
    } 

}
