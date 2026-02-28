package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class UploadContentInfoStructure {

    public String contentName;

    public Long contentSize;

    public String contentDesc;

    public Long comlexFlag;

    public String getContentName() {
        return contentName;
    } 

    public void setContentName(String contentName) {
        this.contentName = contentName; 
    } 

    public Long getContentSize() {
        return contentSize;
    } 

    public void setContentSize(Long contentSize) {
        this.contentSize = contentSize; 
    } 

    public String getContentDesc() {
        return contentDesc;
    } 

    public void setContentDesc(String contentDesc) {
        this.contentDesc = contentDesc; 
    } 

    public Long getComlexFlag() {
        return comlexFlag;
    } 

    public void setComlexFlag(Long comlexFlag) {
        this.comlexFlag = comlexFlag; 
    } 

}
