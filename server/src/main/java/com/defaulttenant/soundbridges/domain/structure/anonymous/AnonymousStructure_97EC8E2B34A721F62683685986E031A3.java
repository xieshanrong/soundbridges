package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_97EC8E2B34A721F62683685986E031A3 {

    public ZonedDateTime createdTime;

    public ZonedDateTime updatedTime;

    public String fileUrl;

    public String fileContent;

    public String contentId;

    public ZonedDateTime getCreatedTime() {
        return createdTime;
    } 

    public void setCreatedTime(ZonedDateTime createdTime) {
        this.createdTime = createdTime; 
    } 

    public ZonedDateTime getUpdatedTime() {
        return updatedTime;
    } 

    public void setUpdatedTime(ZonedDateTime updatedTime) {
        this.updatedTime = updatedTime; 
    } 

    public String getFileUrl() {
        return fileUrl;
    } 

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl; 
    } 

    public String getFileContent() {
        return fileContent;
    } 

    public void setFileContent(String fileContent) {
        this.fileContent = fileContent; 
    } 

    public String getContentId() {
        return contentId;
    } 

    public void setContentId(String contentId) {
        this.contentId = contentId; 
    } 

}
