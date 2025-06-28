package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_ABB4C4D44240C031A5892661521ACBAD {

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
