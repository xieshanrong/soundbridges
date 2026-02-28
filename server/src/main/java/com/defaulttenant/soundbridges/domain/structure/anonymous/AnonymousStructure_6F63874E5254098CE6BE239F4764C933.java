package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6F63874E5254098CE6BE239F4764C933 {

    public ReadingMaterialCategoryEntity readingMaterialCategory;

    public ReadingMaterialCategoryEntity getReadingMaterialCategory() {
        return readingMaterialCategory;
    } 

    public void setReadingMaterialCategory(ReadingMaterialCategoryEntity readingMaterialCategory) {
        this.readingMaterialCategory = readingMaterialCategory; 
    } 

}
