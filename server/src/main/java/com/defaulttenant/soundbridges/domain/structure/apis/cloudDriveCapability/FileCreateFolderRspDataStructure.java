package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FileCreateFolderRspDataStructure {

    public String parentFileId;

    public String fileId;

    public String type;

    public String fileName;

    public Boolean rapidUpload;

    public Boolean exist;

    public String getParentFileId() {
        return parentFileId;
    } 

    public void setParentFileId(String parentFileId) {
        this.parentFileId = parentFileId; 
    } 

    public String getFileId() {
        return fileId;
    } 

    public void setFileId(String fileId) {
        this.fileId = fileId; 
    } 

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
    } 

    public String getFileName() {
        return fileName;
    } 

    public void setFileName(String fileName) {
        this.fileName = fileName; 
    } 

    public Boolean getRapidUpload() {
        return rapidUpload;
    } 

    public void setRapidUpload(Boolean rapidUpload) {
        this.rapidUpload = rapidUpload; 
    } 

    public Boolean getExist() {
        return exist;
    } 

    public void setExist(Boolean exist) {
        this.exist = exist; 
    } 

}
