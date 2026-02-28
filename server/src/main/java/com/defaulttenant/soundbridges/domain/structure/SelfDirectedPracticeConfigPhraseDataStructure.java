package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.enumeration.PhraseTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.SelfDirectedPracticeTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TemplateEnabledEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SelfDirectedPracticeConfigPhraseDataStructure {

    public SelfDirectedPracticeTypeEnum type;

    public String name;

    public String pinyin;

    public PhraseTypeEnum phraseType;

    public TemplateEnabledEnumEnum status;

    public Long id;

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

    public PhraseTypeEnum getPhraseType() {
        return phraseType;
    } 

    public void setPhraseType(PhraseTypeEnum phraseType) {
        this.phraseType = phraseType; 
    } 

    public TemplateEnabledEnumEnum getStatus() {
        return status;
    } 

    public void setStatus(TemplateEnabledEnumEnum status) {
        this.status = status; 
    } 

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

}
