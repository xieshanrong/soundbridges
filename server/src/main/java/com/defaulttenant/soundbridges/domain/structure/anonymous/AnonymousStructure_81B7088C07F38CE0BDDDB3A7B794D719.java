package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_81B7088C07F38CE0BDDDB3A7B794D719 {

    public AnonymousStructure_ADE4DBE857F8546FE602502262F57096 readingMaterialCategory;

    public AnonymousStructure_ADE4DBE857F8546FE602502262F57096 getReadingMaterialCategory() {
        return readingMaterialCategory;
    } 

    public void setReadingMaterialCategory(AnonymousStructure_ADE4DBE857F8546FE602502262F57096 readingMaterialCategory) {
        this.readingMaterialCategory = readingMaterialCategory; 
    } 

}
