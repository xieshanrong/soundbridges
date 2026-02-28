package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CreateFolderBodyStructure {

    public String parentFileId;

    public String name;

    public String fileRenameMode = "refuse";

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

    public String getFileRenameMode() {
        return fileRenameMode;
    } 

    public void setFileRenameMode(String fileRenameMode) {
        this.fileRenameMode = fileRenameMode; 
    } 

}
