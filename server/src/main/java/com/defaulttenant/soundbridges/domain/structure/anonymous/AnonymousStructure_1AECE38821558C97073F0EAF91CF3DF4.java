package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.NovelChaptersEntity; 
import com.defaulttenant.soundbridges.domain.entities.NovelContentEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1AECE38821558C97073F0EAF91CF3DF4 {

    public ReadingMaterialCategoryEntity readingMaterialCategory;

    public NovelChaptersEntity novelChapters;

    public NovelContentEntity novelContent;

    public ReadingMaterialCategoryEntity getReadingMaterialCategory() {
        return readingMaterialCategory;
    } 

    public void setReadingMaterialCategory(ReadingMaterialCategoryEntity readingMaterialCategory) {
        this.readingMaterialCategory = readingMaterialCategory; 
    } 

    public NovelChaptersEntity getNovelChapters() {
        return novelChapters;
    } 

    public void setNovelChapters(NovelChaptersEntity novelChapters) {
        this.novelChapters = novelChapters; 
    } 

    public NovelContentEntity getNovelContent() {
        return novelContent;
    } 

    public void setNovelContent(NovelContentEntity novelContent) {
        this.novelContent = novelContent; 
    } 

}
