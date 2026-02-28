package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class NewContentStructure {

    public String contentID;

    public String contentName;

    public String isNeedUpload;

    public Long fileEtag;

    public Long fileVersion;

    public Long overridenFlag;

    public String getContentID() {
        return contentID;
    } 

    public void setContentID(String contentID) {
        this.contentID = contentID; 
    } 

    public String getContentName() {
        return contentName;
    } 

    public void setContentName(String contentName) {
        this.contentName = contentName; 
    } 

    public String getIsNeedUpload() {
        return isNeedUpload;
    } 

    public void setIsNeedUpload(String isNeedUpload) {
        this.isNeedUpload = isNeedUpload; 
    } 

    public Long getFileEtag() {
        return fileEtag;
    } 

    public void setFileEtag(Long fileEtag) {
        this.fileEtag = fileEtag; 
    } 

    public Long getFileVersion() {
        return fileVersion;
    } 

    public void setFileVersion(Long fileVersion) {
        this.fileVersion = fileVersion; 
    } 

    public Long getOverridenFlag() {
        return overridenFlag;
    } 

    public void setOverridenFlag(Long overridenFlag) {
        this.overridenFlag = overridenFlag; 
    } 

}
