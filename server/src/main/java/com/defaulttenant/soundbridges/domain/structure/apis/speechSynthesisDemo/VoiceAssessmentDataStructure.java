package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class VoiceAssessmentDataStructure {

    public String filename;

    public String content;

    public String reference_text;

    public List<String> pinyin = new ArrayList<>();

    public String getFilename() {
        return filename;
    } 

    public void setFilename(String filename) {
        this.filename = filename; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public String getReference_text() {
        return reference_text;
    } 

    public void setReference_text(String reference_text) {
        this.reference_text = reference_text; 
    } 

    public List<String> getPinyin() {
        return pinyin;
    } 

    public void setPinyin(List<String> pinyin) {
        this.pinyin = pinyin; 
    } 

}
