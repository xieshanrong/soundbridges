package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_68C74924E5F49B01D92AAC69819A3E08 {

    public Long id;

    public String content;

    public Long cateId;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public Long getCateId() {
        return cateId;
    } 

    public void setCateId(Long cateId) {
        this.cateId = cateId; 
    } 

}
