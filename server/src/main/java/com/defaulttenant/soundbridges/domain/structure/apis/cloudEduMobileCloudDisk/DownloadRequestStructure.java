package com.defaulttenant.soundbridges.domain.structure.apis.cloudEduMobileCloudDisk; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class DownloadRequestStructure {

    public String contentID;

    public String OwnerMSISDN;

    public String getContentID() {
        return contentID;
    } 

    public void setContentID(String contentID) {
        this.contentID = contentID; 
    } 

    public String getOwnerMSISDN() {
        return OwnerMSISDN;
    } 

    public void setOwnerMSISDN(String OwnerMSISDN) {
        this.OwnerMSISDN = OwnerMSISDN; 
    } 

}
