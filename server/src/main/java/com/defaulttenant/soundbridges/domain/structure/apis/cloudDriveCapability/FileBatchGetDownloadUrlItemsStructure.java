package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FileBatchGetDownloadUrlItemsStructure {

    public String fileId;

    public String errCode;

    public String message;

    public String url;

    public String expiration;

    public Long size;

    public String getFileId() {
        return fileId;
    } 

    public void setFileId(String fileId) {
        this.fileId = fileId; 
    } 

    public String getErrCode() {
        return errCode;
    } 

    public void setErrCode(String errCode) {
        this.errCode = errCode; 
    } 

    public String getMessage() {
        return message;
    } 

    public void setMessage(String message) {
        this.message = message; 
    } 

    public String getUrl() {
        return url;
    } 

    public void setUrl(String url) {
        this.url = url; 
    } 

    public String getExpiration() {
        return expiration;
    } 

    public void setExpiration(String expiration) {
        this.expiration = expiration; 
    } 

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

}
