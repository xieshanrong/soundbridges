package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.enumeration.ContentTypeEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CreateSessionContentDataStructure {

    public Long id;

    public String content;

    public ContentTypeEnumEnum type;

    public String mediaUrl;

    public Boolean isUser;

    public String duration;

    public String editedText;

    public String size;

    public String title;

    public String audioUUid;

    public String operationType;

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

    public ContentTypeEnumEnum getType() {
        return type;
    } 

    public void setType(ContentTypeEnumEnum type) {
        this.type = type; 
    } 

    public String getMediaUrl() {
        return mediaUrl;
    } 

    public void setMediaUrl(String mediaUrl) {
        this.mediaUrl = mediaUrl; 
    } 

    public Boolean getIsUser() {
        return isUser;
    } 

    public void setIsUser(Boolean isUser) {
        this.isUser = isUser; 
    } 

    public String getDuration() {
        return duration;
    } 

    public void setDuration(String duration) {
        this.duration = duration; 
    } 

    public String getEditedText() {
        return editedText;
    } 

    public void setEditedText(String editedText) {
        this.editedText = editedText; 
    } 

    public String getSize() {
        return size;
    } 

    public void setSize(String size) {
        this.size = size; 
    } 

    public String getTitle() {
        return title;
    } 

    public void setTitle(String title) {
        this.title = title; 
    } 

    public String getAudioUUid() {
        return audioUUid;
    } 

    public void setAudioUUid(String audioUUid) {
        this.audioUUid = audioUUid; 
    } 

    public String getOperationType() {
        return operationType;
    } 

    public void setOperationType(String operationType) {
        this.operationType = operationType; 
    } 

}
