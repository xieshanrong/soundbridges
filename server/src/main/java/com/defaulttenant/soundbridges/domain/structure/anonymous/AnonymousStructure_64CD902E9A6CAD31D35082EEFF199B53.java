package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_64CD902E9A6CAD31D35082EEFF199B53 {

    public AnonymousStructure_F445FF0DB3037651916BCA3DDCCE0133 readingMaterialCategory;

    public AnonymousStructure_F445FF0DB3037651916BCA3DDCCE0133 getReadingMaterialCategory() {
        return readingMaterialCategory;
    } 

    public void setReadingMaterialCategory(AnonymousStructure_F445FF0DB3037651916BCA3DDCCE0133 readingMaterialCategory) {
        this.readingMaterialCategory = readingMaterialCategory; 
    } 

}
