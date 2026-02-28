package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.HashMap; 
import java.util.Map; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FormInfoStructure {

    public String uploadUrl;

    public String dataField;

    public Map<String, String> formData = new HashMap<>();

    public String getUploadUrl() {
        return uploadUrl;
    } 

    public void setUploadUrl(String uploadUrl) {
        this.uploadUrl = uploadUrl; 
    } 

    public String getDataField() {
        return dataField;
    } 

    public void setDataField(String dataField) {
        this.dataField = dataField; 
    } 

    public Map<String, String> getFormData() {
        return formData;
    } 

    public void setFormData(Map<String, String> formData) {
        this.formData = formData; 
    } 

}
