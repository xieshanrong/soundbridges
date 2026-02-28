package com.defaulttenant.soundbridges.domain.structure.apis.AudioEvaluation; 

import com.defaulttenant.soundbridges.annotation.UnionTypes; 
import com.defaulttenant.soundbridges.config.UnionTypeParseDeserializer; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class Assessment_req_detailsStructure {

    public String filename;

    public String content;

    public String reference_text;

    @UnionTypes("[{\"type\":\"java.lang.String\"},{\"type\":\"java.util.List\",\"valueArguments\":[{\"type\":\"java.lang.String\"}]}]")
    @JsonDeserialize(using = UnionTypeParseDeserializer.class)
    public Object pinyin;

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

    public Object getPinyin() {
        return pinyin;
    } 

    public void setPinyin(Object pinyin) {
        this.pinyin = pinyin; 
    } 

}
