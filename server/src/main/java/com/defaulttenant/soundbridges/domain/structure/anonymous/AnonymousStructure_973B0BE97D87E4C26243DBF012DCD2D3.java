package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.NovelContentEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_973B0BE97D87E4C26243DBF012DCD2D3 {

    public NovelContentEntity novelContent;

    public NovelContentEntity getNovelContent() {
        return novelContent;
    } 

    public void setNovelContent(NovelContentEntity novelContent) {
        this.novelContent = novelContent; 
    } 

}
