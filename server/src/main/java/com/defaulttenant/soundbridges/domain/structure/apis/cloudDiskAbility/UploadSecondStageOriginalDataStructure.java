package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UploadSecondStageOriginalDataStructure {

    public String authorization;

    public String contentType;

    public String range;

    public String contentSize;

    public String uploadTaskID;

    public String redirectionUrl;

    public String data;

    public String getAuthorization() {
        return authorization;
    } 

    public void setAuthorization(String authorization) {
        this.authorization = authorization; 
    } 

    public String getContentType() {
        return contentType;
    } 

    public void setContentType(String contentType) {
        this.contentType = contentType; 
    } 

    public String getRange() {
        return range;
    } 

    public void setRange(String range) {
        this.range = range; 
    } 

    public String getContentSize() {
        return contentSize;
    } 

    public void setContentSize(String contentSize) {
        this.contentSize = contentSize; 
    } 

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

    public String getData() {
        return data;
    } 

    public void setData(String data) {
        this.data = data; 
    } 

}
