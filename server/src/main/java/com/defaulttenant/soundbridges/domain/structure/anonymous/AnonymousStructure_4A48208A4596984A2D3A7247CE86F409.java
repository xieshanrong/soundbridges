package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_4A48208A4596984A2D3A7247CE86F409 {

    public Long uploadId;

    public String contentId;

    public String userid;

    public Long getUploadId() {
        return uploadId;
    } 

    public void setUploadId(Long uploadId) {
        this.uploadId = uploadId; 
    } 

    public String getContentId() {
        return contentId;
    } 

    public void setContentId(String contentId) {
        this.contentId = contentId; 
    } 

    public String getUserid() {
        return userid;
    } 

    public void setUserid(String userid) {
        this.userid = userid; 
    } 

}
