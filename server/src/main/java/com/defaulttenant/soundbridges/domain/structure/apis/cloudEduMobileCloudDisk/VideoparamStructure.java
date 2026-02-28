package com.defaulttenant.soundbridges.domain.structure.apis.cloudEduMobileCloudDisk; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class VideoparamStructure {

    public DownloadRequestStructure downloadRequest;

    public DownloadRequestStructure getDownloadRequest() {
        return downloadRequest;
    } 

    public void setDownloadRequest(DownloadRequestStructure downloadRequest) {
        this.downloadRequest = downloadRequest; 
    } 

}
