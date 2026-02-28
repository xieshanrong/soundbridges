package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UploadThirdStageRspDataStructure {

    public String fileId;

    public String parentFileId;

    public String name;

    public String type;

    public String fileExtension;

    public String category;

    public String createdAt;

    public String updatedAt;

    public Boolean starred;

    public Long size;

    public String contentHash;

    public String contentHashAlgorithm;

    public String revisionId;

    public String getFileId() {
        return fileId;
    } 

    public void setFileId(String fileId) {
        this.fileId = fileId; 
    } 

    public String getParentFileId() {
        return parentFileId;
    } 

    public void setParentFileId(String parentFileId) {
        this.parentFileId = parentFileId; 
    } 

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
    } 

    public String getFileExtension() {
        return fileExtension;
    } 

    public void setFileExtension(String fileExtension) {
        this.fileExtension = fileExtension; 
    } 

    public String getCategory() {
        return category;
    } 

    public void setCategory(String category) {
        this.category = category; 
    } 

    public String getCreatedAt() {
        return createdAt;
    } 

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt; 
    } 

    public String getUpdatedAt() {
        return updatedAt;
    } 

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt; 
    } 

    public Boolean getStarred() {
        return starred;
    } 

    public void setStarred(Boolean starred) {
        this.starred = starred; 
    } 

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

    public String getContentHash() {
        return contentHash;
    } 

    public void setContentHash(String contentHash) {
        this.contentHash = contentHash; 
    } 

    public String getContentHashAlgorithm() {
        return contentHashAlgorithm;
    } 

    public void setContentHashAlgorithm(String contentHashAlgorithm) {
        this.contentHashAlgorithm = contentHashAlgorithm; 
    } 

    public String getRevisionId() {
        return revisionId;
    } 

    public void setRevisionId(String revisionId) {
        this.revisionId = revisionId; 
    } 

}
