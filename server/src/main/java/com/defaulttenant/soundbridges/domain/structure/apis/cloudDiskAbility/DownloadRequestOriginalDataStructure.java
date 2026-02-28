package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class DownloadRequestOriginalDataStructure {

    public String accesstoken;

    public String deviceid;

    public String channelid;

    public String contentID;

    public String ownerMSISDN;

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

    public String getContentID() {
        return contentID;
    } 

    public void setContentID(String contentID) {
        this.contentID = contentID; 
    } 

    public String getOwnerMSISDN() {
        return ownerMSISDN;
    } 

    public void setOwnerMSISDN(String ownerMSISDN) {
        this.ownerMSISDN = ownerMSISDN; 
    } 

}
