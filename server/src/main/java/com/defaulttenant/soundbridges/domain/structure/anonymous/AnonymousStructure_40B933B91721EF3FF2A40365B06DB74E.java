package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_40B933B91721EF3FF2A40365B06DB74E {

    public AnonymousStructure_116E6F10DDD46A848F3C88CBAE45BA67 readingMaterialCategory;

    public AnonymousStructure_61883F87FD68B89D245CEE441F6AB8B6 materialDetail;

    public AnonymousStructure_116E6F10DDD46A848F3C88CBAE45BA67 getReadingMaterialCategory() {
        return readingMaterialCategory;
    } 

    public void setReadingMaterialCategory(AnonymousStructure_116E6F10DDD46A848F3C88CBAE45BA67 readingMaterialCategory) {
        this.readingMaterialCategory = readingMaterialCategory; 
    } 

    public AnonymousStructure_61883F87FD68B89D245CEE441F6AB8B6 getMaterialDetail() {
        return materialDetail;
    } 

    public void setMaterialDetail(AnonymousStructure_61883F87FD68B89D245CEE441F6AB8B6 materialDetail) {
        this.materialDetail = materialDetail; 
    } 

}
