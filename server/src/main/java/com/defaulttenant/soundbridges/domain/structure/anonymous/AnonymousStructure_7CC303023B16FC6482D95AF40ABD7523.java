package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523 {

    public FileUploadRecordEntity fileUploadRecord;

    public FileUploadRecordEntity getFileUploadRecord() {
        return fileUploadRecord;
    } 

    public void setFileUploadRecord(FileUploadRecordEntity fileUploadRecord) {
        this.fileUploadRecord = fileUploadRecord; 
    } 

}
