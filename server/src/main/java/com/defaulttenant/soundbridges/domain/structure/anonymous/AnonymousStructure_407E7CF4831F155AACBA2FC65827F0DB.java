package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_407E7CF4831F155AACBA2FC65827F0DB {

    public Long materialCategoryId;

    public Long materialConfigId;

    public Long getMaterialCategoryId() {
        return materialCategoryId;
    } 

    public void setMaterialCategoryId(Long materialCategoryId) {
        this.materialCategoryId = materialCategoryId; 
    } 

    public Long getMaterialConfigId() {
        return materialConfigId;
    } 

    public void setMaterialConfigId(Long materialConfigId) {
        this.materialConfigId = materialConfigId; 
    } 

}
