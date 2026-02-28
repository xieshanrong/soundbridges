package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF {

    public ReadingMaterialCategoryEntity readingMaterialCategory;

    public SoundMaterialConfigEntity soundMaterialConfig;

    public ReadingMaterialCategoryEntity getReadingMaterialCategory() {
        return readingMaterialCategory;
    } 

    public void setReadingMaterialCategory(ReadingMaterialCategoryEntity readingMaterialCategory) {
        this.readingMaterialCategory = readingMaterialCategory; 
    } 

    public SoundMaterialConfigEntity getSoundMaterialConfig() {
        return soundMaterialConfig;
    } 

    public void setSoundMaterialConfig(SoundMaterialConfigEntity soundMaterialConfig) {
        this.soundMaterialConfig = soundMaterialConfig; 
    } 

}
