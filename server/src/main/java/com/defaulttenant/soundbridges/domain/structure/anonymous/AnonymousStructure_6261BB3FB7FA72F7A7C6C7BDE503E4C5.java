package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6261BB3FB7FA72F7A7C6C7BDE503E4C5 {

    public AnonymousStructure_F9136E7C489C4053C7CC04C0172102CA readingMaterialCategory;

    public AnonymousStructure_F9136E7C489C4053C7CC04C0172102CA getReadingMaterialCategory() {
        return readingMaterialCategory;
    } 

    public void setReadingMaterialCategory(AnonymousStructure_F9136E7C489C4053C7CC04C0172102CA readingMaterialCategory) {
        this.readingMaterialCategory = readingMaterialCategory; 
    } 

}
