package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UploadFileRequestOriginalDataStructure {

    public String appid;

    public String secretkey;

    public String accesstoken;

    public String deviceid;

    public String channelid;

    public Long totalSize;

    public UploadContentListStructure uploadContentList;

    public String newCatalogName;

    public String parentCatalogID;

    public String getAppid() {
        return appid;
    } 

    public void setAppid(String appid) {
        this.appid = appid; 
    } 

    public String getSecretkey() {
        return secretkey;
    } 

    public void setSecretkey(String secretkey) {
        this.secretkey = secretkey; 
    } 

    public String getAccesstoken() {
        return accesstoken;
    } 

    public void setAccesstoken(String accesstoken) {
        this.accesstoken = accesstoken; 
    } 

    public String getDeviceid() {
        return deviceid;
    } 

    public void setDeviceid(String deviceid) {
        this.deviceid = deviceid; 
    } 

    public String getChannelid() {
        return channelid;
    } 

    public void setChannelid(String channelid) {
        this.channelid = channelid; 
    } 

    public Long getTotalSize() {
        return totalSize;
    } 

    public void setTotalSize(Long totalSize) {
        this.totalSize = totalSize; 
    } 

    public UploadContentListStructure getUploadContentList() {
        return uploadContentList;
    } 

    public void setUploadContentList(UploadContentListStructure uploadContentList) {
        this.uploadContentList = uploadContentList; 
    } 

    public String getNewCatalogName() {
        return newCatalogName;
    } 

    public void setNewCatalogName(String newCatalogName) {
        this.newCatalogName = newCatalogName; 
    } 

    public String getParentCatalogID() {
        return parentCatalogID;
    } 

    public void setParentCatalogID(String parentCatalogID) {
        this.parentCatalogID = parentCatalogID; 
    } 

}
