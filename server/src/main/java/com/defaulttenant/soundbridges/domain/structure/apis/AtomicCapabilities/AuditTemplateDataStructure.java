package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AuditTemplateDataStructure {

    public Long result;

    public String resultDesc;

    public String templateID;

    public Long getResult() {
        return result;
    } 

    public void setResult(Long result) {
        this.result = result; 
    } 

    public String getResultDesc() {
        return resultDesc;
    } 

    public void setResultDesc(String resultDesc) {
        this.resultDesc = resultDesc; 
    } 

    public String getTemplateID() {
        return templateID;
    } 

    public void setTemplateID(String templateID) {
        this.templateID = templateID; 
    } 

}
