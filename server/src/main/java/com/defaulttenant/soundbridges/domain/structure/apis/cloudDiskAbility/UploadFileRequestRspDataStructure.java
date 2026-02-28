package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UploadFileRequestRspDataStructure {

    public String uploadTaskID;

    public String redirectionUrl;

    public NewContentIDListStructure newContentIDList;

    public String catalogIDList;

    public String isSlice;

    public String getUploadTaskID() {
        return uploadTaskID;
    } 

    public void setUploadTaskID(String uploadTaskID) {
        this.uploadTaskID = uploadTaskID; 
    } 

    public String getRedirectionUrl() {
        return redirectionUrl;
    } 

    public void setRedirectionUrl(String redirectionUrl) {
        this.redirectionUrl = redirectionUrl; 
    } 

    public NewContentIDListStructure getNewContentIDList() {
        return newContentIDList;
    } 

    public void setNewContentIDList(NewContentIDListStructure newContentIDList) {
        this.newContentIDList = newContentIDList; 
    } 

    public String getCatalogIDList() {
        return catalogIDList;
    } 

    public void setCatalogIDList(String catalogIDList) {
        this.catalogIDList = catalogIDList; 
    } 

    public String getIsSlice() {
        return isSlice;
    } 

    public void setIsSlice(String isSlice) {
        this.isSlice = isSlice; 
    } 

}
