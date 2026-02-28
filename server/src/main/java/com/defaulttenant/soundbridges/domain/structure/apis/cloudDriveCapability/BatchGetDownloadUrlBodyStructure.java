package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class BatchGetDownloadUrlBodyStructure {

    public List<String> fileIds = new ArrayList<>();

    public Long expireSec = 86400L;

    public List<String> getFileIds() {
        return fileIds;
    } 

    public void setFileIds(List<String> fileIds) {
        this.fileIds = fileIds; 
    } 

    public Long getExpireSec() {
        return expireSec;
    } 

    public void setExpireSec(Long expireSec) {
        this.expireSec = expireSec; 
    } 

}
