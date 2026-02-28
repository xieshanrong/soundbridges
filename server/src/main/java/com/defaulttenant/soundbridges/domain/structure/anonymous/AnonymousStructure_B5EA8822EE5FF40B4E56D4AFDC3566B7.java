package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_B5EA8822EE5FF40B4E56D4AFDC3566B7 {

    public AnonymousStructure_97EC8E2B34A721F62683685986E031A3 fileUploadRecord;

    public AnonymousStructure_97EC8E2B34A721F62683685986E031A3 getFileUploadRecord() {
        return fileUploadRecord;
    } 

    public void setFileUploadRecord(AnonymousStructure_97EC8E2B34A721F62683685986E031A3 fileUploadRecord) {
        this.fileUploadRecord = fileUploadRecord; 
    } 

}
