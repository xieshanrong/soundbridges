package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_15666B645C786AEF0F6313CBBA53889B {

    public MaterialDetailEntity materialDetail;

    public ReadingMaterialCategoryEntity readingMaterialCategory;

    public MaterialDetailEntity getMaterialDetail() {
        return materialDetail;
    } 

    public void setMaterialDetail(MaterialDetailEntity materialDetail) {
        this.materialDetail = materialDetail; 
    } 

    public ReadingMaterialCategoryEntity getReadingMaterialCategory() {
        return readingMaterialCategory;
    } 

    public void setReadingMaterialCategory(ReadingMaterialCategoryEntity readingMaterialCategory) {
        this.readingMaterialCategory = readingMaterialCategory; 
    } 

}
