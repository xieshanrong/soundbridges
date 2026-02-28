package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.TemplateEnabledEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7E0E322B075EBC3764C23D4820BD5BF0 {

    public Long id;

    public ZonedDateTime createdTime;

    public ZonedDateTime updatedTime;

    public String templateId;

    public String templateContent;

    public TemplateEnabledEnumEnum status;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public ZonedDateTime getCreatedTime() {
        return createdTime;
    } 

    public void setCreatedTime(ZonedDateTime createdTime) {
        this.createdTime = createdTime; 
    } 

    public ZonedDateTime getUpdatedTime() {
        return updatedTime;
    } 

    public void setUpdatedTime(ZonedDateTime updatedTime) {
        this.updatedTime = updatedTime; 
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

}
