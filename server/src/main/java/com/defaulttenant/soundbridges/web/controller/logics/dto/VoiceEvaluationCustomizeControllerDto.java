package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import java.util.List; 

public class VoiceEvaluationCustomizeControllerDto {

    public String reference_text;

    public List<String> pinyin;

    public String filename;

    public String targetId;

    public String materialId;

    public String type;

    public String readRecordId;

    public String content;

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

    public String getFilename() {
        return filename;
    } 

    public void setFilename(String filename) {
        this.filename = filename; 
    } 

    public String getTargetId() {
        return targetId;
    } 

    public void setTargetId(String targetId) {
        this.targetId = targetId; 
    } 

    public String getMaterialId() {
        return materialId;
    } 

    public void setMaterialId(String materialId) {
        this.materialId = materialId; 
    } 

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
    } 

    public String getReadRecordId() {
        return readRecordId;
    } 

    public void setReadRecordId(String readRecordId) {
        this.readRecordId = readRecordId; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

}
