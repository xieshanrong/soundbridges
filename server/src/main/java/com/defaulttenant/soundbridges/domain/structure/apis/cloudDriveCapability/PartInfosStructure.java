package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class PartInfosStructure {

    public Long partNumber;

    public String uploadUrl;

    public Long getPartNumber() {
        return partNumber;
    } 

    public void setPartNumber(Long partNumber) {
        this.partNumber = partNumber; 
    } 

    public String getUploadUrl() {
        return uploadUrl;
    } 

    public void setUploadUrl(String uploadUrl) {
        this.uploadUrl = uploadUrl; 
    } 

}
