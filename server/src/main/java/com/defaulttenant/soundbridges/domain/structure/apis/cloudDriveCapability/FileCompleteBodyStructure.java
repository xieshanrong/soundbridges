package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FileCompleteBodyStructure {

    public String fileId;

    public String uploadId;

    public String contentHash;

    public String contentHashAlgorithm;

    public String getFileId() {
        return fileId;
    } 

    public void setFileId(String fileId) {
        this.fileId = fileId; 
    } 

    public String getUploadId() {
        return uploadId;
    } 

    public void setUploadId(String uploadId) {
        this.uploadId = uploadId; 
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

}
