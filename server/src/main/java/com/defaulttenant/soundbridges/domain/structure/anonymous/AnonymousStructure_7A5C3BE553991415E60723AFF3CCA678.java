package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.IsReadEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7A5C3BE553991415E60723AFF3CCA678 {

    public Long id;

    public String chapterName;

    public String chapterSeveral;

    public String sort;

    public Long chapterId;

    public Long readId;

    public Long readNode;

    public IsReadEnumEnum isReadAll;

    public IsReadEnumEnum isShadowing;

    public Long frequency;

    public ZonedDateTime updatedTime;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getChapterName() {
        return chapterName;
    } 

    public void setChapterName(String chapterName) {
        this.chapterName = chapterName; 
    } 

    public String getChapterSeveral() {
        return chapterSeveral;
    } 

    public void setChapterSeveral(String chapterSeveral) {
        this.chapterSeveral = chapterSeveral; 
    } 

    public String getSort() {
        return sort;
    } 

    public void setSort(String sort) {
        this.sort = sort; 
    } 

    public Long getChapterId() {
        return chapterId;
    } 

    public void setChapterId(Long chapterId) {
        this.chapterId = chapterId; 
    } 

    public Long getReadId() {
        return readId;
    } 

    public void setReadId(Long readId) {
        this.readId = readId; 
    } 

    public Long getReadNode() {
        return readNode;
    } 

    public void setReadNode(Long readNode) {
        this.readNode = readNode; 
    } 

    public IsReadEnumEnum getIsReadAll() {
        return isReadAll;
    } 

    public void setIsReadAll(IsReadEnumEnum isReadAll) {
        this.isReadAll = isReadAll; 
    } 

    public IsReadEnumEnum getIsShadowing() {
        return isShadowing;
    } 

    public void setIsShadowing(IsReadEnumEnum isShadowing) {
        this.isShadowing = isShadowing; 
    } 

    public Long getFrequency() {
        return frequency;
    } 

    public void setFrequency(Long frequency) {
        this.frequency = frequency; 
    } 

    public ZonedDateTime getUpdatedTime() {
        return updatedTime;
    } 

    public void setUpdatedTime(ZonedDateTime updatedTime) {
        this.updatedTime = updatedTime; 
    } 

}
