package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.NovelChapterReadEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1 {

    public NovelChapterReadEntity novelChapterRead;

    public NovelChapterReadEntity getNovelChapterRead() {
        return novelChapterRead;
    } 

    public void setNovelChapterRead(NovelChapterReadEntity novelChapterRead) {
        this.novelChapterRead = novelChapterRead; 
    } 

}
