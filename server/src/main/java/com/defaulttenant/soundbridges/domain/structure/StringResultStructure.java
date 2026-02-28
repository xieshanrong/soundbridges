package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class StringResultStructure {

    public String contentID;

    public String downloadURL;

    public String getContentID() {
        return contentID;
    } 

    public void setContentID(String contentID) {
        this.contentID = contentID; 
    } 

    public String getDownloadURL() {
        return downloadURL;
    } 

    public void setDownloadURL(String downloadURL) {
        this.downloadURL = downloadURL; 
    } 

}
