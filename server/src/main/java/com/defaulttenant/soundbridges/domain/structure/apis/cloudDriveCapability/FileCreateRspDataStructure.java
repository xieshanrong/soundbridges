package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FileCreateRspDataStructure {

    public String parentFileId;

    public String fileId;

    public String type;

    public String fileName;

    public Boolean rapidUpload;

    public String uploadId;

    public List<PartInfosStructure> partInfos = new ArrayList<>();

    public FormInfoStructure formInfo;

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

    public String getUploadId() {
        return uploadId;
    } 

    public void setUploadId(String uploadId) {
        this.uploadId = uploadId; 
    } 

    public List<PartInfosStructure> getPartInfos() {
        return partInfos;
    } 

    public void setPartInfos(List<PartInfosStructure> partInfos) {
        this.partInfos = partInfos; 
    } 

    public FormInfoStructure getFormInfo() {
        return formInfo;
    } 

    public void setFormInfo(FormInfoStructure formInfo) {
        this.formInfo = formInfo; 
    } 

}
