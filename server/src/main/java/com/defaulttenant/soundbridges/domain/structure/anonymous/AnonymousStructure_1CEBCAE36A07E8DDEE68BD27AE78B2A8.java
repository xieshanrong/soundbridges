package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.TemplateEnabledEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1CEBCAE36A07E8DDEE68BD27AE78B2A8 {

    public Long id;

    public String templateId;

    public String templateContent;

    public TemplateEnabledEnumEnum status;

    public String templateUrl;

    public String preTemplateUrl;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getTemplateId() {
        return templateId;
    } 

    public void setTemplateId(String templateId) {
        this.templateId = templateId; 
    } 

    public String getTemplateContent() {
        return templateContent;
    } 

    public void setTemplateContent(String templateContent) {
        this.templateContent = templateContent; 
    } 

    public TemplateEnabledEnumEnum getStatus() {
        return status;
    } 

    public void setStatus(TemplateEnabledEnumEnum status) {
        this.status = status; 
    } 

    public String getTemplateUrl() {
        return templateUrl;
    } 

    public void setTemplateUrl(String templateUrl) {
        this.templateUrl = templateUrl; 
    } 

    public String getPreTemplateUrl() {
        return preTemplateUrl;
    } 

    public void setPreTemplateUrl(String preTemplateUrl) {
        this.preTemplateUrl = preTemplateUrl; 
    } 

}
