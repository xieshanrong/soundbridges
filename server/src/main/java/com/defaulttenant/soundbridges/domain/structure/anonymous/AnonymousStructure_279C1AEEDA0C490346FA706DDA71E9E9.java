package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.NovelChaptersEntity; 
import com.defaulttenant.soundbridges.domain.entities.NovelContentEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_279C1AEEDA0C490346FA706DDA71E9E9 {

    public NovelChaptersEntity novelChapters;

    public NovelContentEntity novelContent;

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
