package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.NovelChaptersEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_649E948143876FEB26A5B8037A29C7CB {

    public NovelChaptersEntity novelChapters;

    public NovelChaptersEntity getNovelChapters() {
        return novelChapters;
    } 

    public void setNovelChapters(NovelChaptersEntity novelChapters) {
        this.novelChapters = novelChapters; 
    } 

}
