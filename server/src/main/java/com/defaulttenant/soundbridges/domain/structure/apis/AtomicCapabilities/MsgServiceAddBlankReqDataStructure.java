package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class MsgServiceAddBlankReqDataStructure {

    public String templateName;

    public String description;

    public Boolean submit;

    public String getTemplateName() {
        return templateName;
    } 

    public void setTemplateName(String templateName) {
        this.templateName = templateName; 
    } 

    public String getDescription() {
        return description;
    } 

    public void setDescription(String description) {
        this.description = description; 
    } 

    public Boolean getSubmit() {
        return submit;
    } 

    public void setSubmit(Boolean submit) {
        this.submit = submit; 
    } 

}
