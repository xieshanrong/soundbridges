package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.entities.MaterialRecordFrequencyEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_327A5566C2427BF398E17DC98C1E2844 {

    public MaterialRecordFrequencyEntity materialRecordFrequency;

    public MaterialDetailEntity materialDetail;

    public ReadingMaterialCategoryEntity readingMaterialCategory;

    public MaterialRecordFrequencyEntity getMaterialRecordFrequency() {
        return materialRecordFrequency;
    } 

    public void setMaterialRecordFrequency(MaterialRecordFrequencyEntity materialRecordFrequency) {
        this.materialRecordFrequency = materialRecordFrequency; 
    } 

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
