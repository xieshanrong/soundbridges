package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.PhraseTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.SelfDirectedPracticeTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TemplateEnabledEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F41860F27DE2E41501FC2559A39EA308 {

    public SelfDirectedPracticeTypeEnum type;

    public String name;

    public String pinyin;

    public TemplateEnabledEnumEnum status;

    public PhraseTypeEnum phraseType;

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

    public TemplateEnabledEnumEnum getStatus() {
        return status;
    } 

    public void setStatus(TemplateEnabledEnumEnum status) {
        this.status = status; 
    } 

    public PhraseTypeEnum getPhraseType() {
        return phraseType;
    } 

    public void setPhraseType(PhraseTypeEnum phraseType) {
        this.phraseType = phraseType; 
    } 

}
