package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.SelfDirectedPracticeTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TemplateEnabledEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F7E51AC186A3E5291EAAD6CD2BDD8732 {

    public SelfDirectedPracticeTypeEnum type;

    public String name;

    public String pinyin;

    public String feedback;

    public String picUrl;

    public TemplateEnabledEnumEnum status;

    public SelfDirectedPracticeTypeEnum getType() {
        return type;
    } 

    public void setType(SelfDirectedPracticeTypeEnum type) {
        this.type = type; 
    } 

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public String getPinyin() {
        return pinyin;
    } 

    public void setPinyin(String pinyin) {
        this.pinyin = pinyin; 
    } 

    public String getFeedback() {
        return feedback;
    } 

    public void setFeedback(String feedback) {
        this.feedback = feedback; 
    } 

    public String getPicUrl() {
        return picUrl;
    } 

    public void setPicUrl(String picUrl) {
        this.picUrl = picUrl; 
    } 

    public TemplateEnabledEnumEnum getStatus() {
        return status;
    } 

    public void setStatus(TemplateEnabledEnumEnum status) {
        this.status = status; 
    } 

}
