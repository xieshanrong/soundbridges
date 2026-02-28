package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class NewCloudUploadThirdStageCustomizeControllerDto {

    public String uploadId;

    public String contentHash;

    public String fileId;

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

    public String getFileId() {
        return fileId;
    } 

    public void setFileId(String fileId) {
        this.fileId = fileId; 
    } 

}
