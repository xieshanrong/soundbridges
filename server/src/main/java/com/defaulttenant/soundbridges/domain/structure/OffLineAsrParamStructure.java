package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class OffLineAsrParamStructure {

    public String fileUrl;

    public String getFileUrl() {
        return fileUrl;
    } 

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl; 
    } 

}
