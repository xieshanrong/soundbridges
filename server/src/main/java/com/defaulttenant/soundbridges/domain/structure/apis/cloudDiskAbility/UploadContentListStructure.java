package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UploadContentListStructure {

    public List<UploadContentInfoStructure> uploadContentInfo = new ArrayList<>();

    public List<UploadContentInfoStructure> getUploadContentInfo() {
        return uploadContentInfo;
    } 

    public void setUploadContentInfo(List<UploadContentInfoStructure> uploadContentInfo) {
        this.uploadContentInfo = uploadContentInfo; 
    } 

}
