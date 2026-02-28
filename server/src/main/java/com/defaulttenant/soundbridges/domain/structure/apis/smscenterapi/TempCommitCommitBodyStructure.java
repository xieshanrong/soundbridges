package com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TempCommitCommitBodyStructure {

    public Long companyId;

    public String templateHeadline;

    public String templateContent;

    public Long type;

    public Long timestamp;

    public String signCode;

    public Long sendAudit;

    public Long category;

    public String svcType;

    public Long templateScene;

    public Long bizAuditorId;

    public Long getCompanyId() {
        return companyId;
    } 

    public void setCompanyId(Long companyId) {
        this.companyId = companyId; 
    } 

    public String getTemplateHeadline() {
        return templateHeadline;
    } 

    public void setTemplateHeadline(String templateHeadline) {
        this.templateHeadline = templateHeadline; 
    } 

    public String getTemplateContent() {
        return templateContent;
    } 

    public void setTemplateContent(String templateContent) {
        this.templateContent = templateContent; 
    } 

    public Long getType() {
        return type;
    } 

    public void setType(Long type) {
        this.type = type; 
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

    public Long getSendAudit() {
        return sendAudit;
    } 

    public void setSendAudit(Long sendAudit) {
        this.sendAudit = sendAudit; 
    } 

    public Long getCategory() {
        return category;
    } 

    public void setCategory(Long category) {
        this.category = category; 
    } 

    public String getSvcType() {
        return svcType;
    } 

    public void setSvcType(String svcType) {
        this.svcType = svcType; 
    } 

    public Long getTemplateScene() {
        return templateScene;
    } 

    public void setTemplateScene(Long templateScene) {
        this.templateScene = templateScene; 
    } 

    public Long getBizAuditorId() {
        return bizAuditorId;
    } 

    public void setBizAuditorId(Long bizAuditorId) {
        this.bizAuditorId = bizAuditorId; 
    } 

}
