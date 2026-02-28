package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AuditTemplateReqDataStructure {

    public List<String> templateIDs = new ArrayList<>();

    public List<String> getTemplateIDs() {
        return templateIDs;
    } 

    public void setTemplateIDs(List<String> templateIDs) {
        this.templateIDs = templateIDs; 
    } 

}
