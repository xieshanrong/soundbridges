package com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TempCommitQueryBodyStructure {

    public Long companyId;

    public Long templateId;

    public Long timestamp;

    public String signCode;

    public Long getCompanyId() {
        return companyId;
    } 

    public void setCompanyId(Long companyId) {
        this.companyId = companyId; 
    } 

    public Long getTemplateId() {
        return templateId;
    } 

    public void setTemplateId(Long templateId) {
        this.templateId = templateId; 
    } 

    public Long getTimestamp() {
        return timestamp;
    } 

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp; 
    } 

    public String getSignCode() {
        return signCode;
    } 

    public void setSignCode(String signCode) {
        this.signCode = signCode; 
    } 

}
