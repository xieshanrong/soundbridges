package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.NovelChapterReadEntity; 
import com.defaulttenant.soundbridges.domain.entities.NovelChaptersEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1DD39FE63E19093105C074B902335D29 {

    public NovelChaptersEntity novelChapters;

    public NovelChapterReadEntity novelChapterRead;

    public NovelChaptersEntity getNovelChapters() {
        return novelChapters;
    } 

    public void setNovelChapters(NovelChaptersEntity novelChapters) {
        this.novelChapters = novelChapters; 
    } 

    public NovelChapterReadEntity getNovelChapterRead() {
        return novelChapterRead;
    } 

    public void setNovelChapterRead(NovelChapterReadEntity novelChapterRead) {
        this.novelChapterRead = novelChapterRead; 
    } 

}
