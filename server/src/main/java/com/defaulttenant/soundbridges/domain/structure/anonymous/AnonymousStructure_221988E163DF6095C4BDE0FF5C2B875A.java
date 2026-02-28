package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_221988E163DF6095C4BDE0FF5C2B875A {

    public AnonymousStructure_69EA1A0749CD196AC051D32A92B0D516 readingMaterialCategory;

    public AnonymousStructure_69EA1A0749CD196AC051D32A92B0D516 getReadingMaterialCategory() {
        return readingMaterialCategory;
    } 

    public void setReadingMaterialCategory(AnonymousStructure_69EA1A0749CD196AC051D32A92B0D516 readingMaterialCategory) {
        this.readingMaterialCategory = readingMaterialCategory; 
    } 

}
