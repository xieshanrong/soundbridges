package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_11DEDC8EA0BEAEAD4B2B5FFCB153F508 {

    public FileUploadRecordEntity fileUploadRecord;

    public AnonymousStructure_463BDA2D2FFCBDF771DC1AEA5C772AEE lCAPUser;

    public FileUploadRecordEntity getFileUploadRecord() {
        return fileUploadRecord;
    } 

    public void setFileUploadRecord(FileUploadRecordEntity fileUploadRecord) {
        this.fileUploadRecord = fileUploadRecord; 
    } 

    public AnonymousStructure_463BDA2D2FFCBDF771DC1AEA5C772AEE getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(AnonymousStructure_463BDA2D2FFCBDF771DC1AEA5C772AEE lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

}
