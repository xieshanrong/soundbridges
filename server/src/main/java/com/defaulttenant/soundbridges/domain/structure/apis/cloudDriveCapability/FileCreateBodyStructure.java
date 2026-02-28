package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FileCreateBodyStructure {

    public String parentFileId;

    public String name;

    public String size;

    public Boolean formUpload = true;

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

    public String getSize() {
        return size;
    } 

    public void setSize(String size) {
        this.size = size; 
    } 

    public Boolean getFormUpload() {
        return formUpload;
    } 

    public void setFormUpload(Boolean formUpload) {
        this.formUpload = formUpload; 
    } 

}
