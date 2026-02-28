package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_41E12317B9A3FCF32310C95F53CCD59F {

    public String preTemplateUrl;

    public String templateUrl;

    public String getPreTemplateUrl() {
        return preTemplateUrl;
    } 

    public void setPreTemplateUrl(String preTemplateUrl) {
        this.preTemplateUrl = preTemplateUrl; 
    } 

    public String getTemplateUrl() {
        return templateUrl;
    } 

    public void setTemplateUrl(String templateUrl) {
        this.templateUrl = templateUrl; 
    } 

}
