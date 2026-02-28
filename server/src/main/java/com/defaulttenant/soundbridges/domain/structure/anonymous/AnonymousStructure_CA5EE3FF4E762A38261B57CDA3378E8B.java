package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_CA5EE3FF4E762A38261B57CDA3378E8B {

    public Long categoryId;

    public String categoryName;

    public String materialDetailIds;

    public Long getCategoryId() {
        return categoryId;
    } 

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId; 
    } 

    public String getCategoryName() {
        return categoryName;
    } 

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName; 
    } 

    public String getMaterialDetailIds() {
        return materialDetailIds;
    } 

    public void setMaterialDetailIds(String materialDetailIds) {
        this.materialDetailIds = materialDetailIds; 
    } 

}
