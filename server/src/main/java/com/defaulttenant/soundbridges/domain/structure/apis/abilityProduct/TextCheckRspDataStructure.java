package com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TextCheckRspDataStructure {

    public String msgId;

    public Long error_code;

    public String conclusion;

    public Long conclusionType;

    public List<TextCheckDataStructure> data = new ArrayList<>();

    public String getMsgId() {
        return msgId;
    } 

    public void setMsgId(String msgId) {
        this.msgId = msgId; 
    } 

    public Long getError_code() {
        return error_code;
    } 

    public void setError_code(Long error_code) {
        this.error_code = error_code; 
    } 

    public String getConclusion() {
        return conclusion;
    } 

    public void setConclusion(String conclusion) {
        this.conclusion = conclusion; 
    } 

    public Long getConclusionType() {
        return conclusionType;
    } 

    public void setConclusionType(Long conclusionType) {
        this.conclusionType = conclusionType; 
    } 

    public List<TextCheckDataStructure> getData() {
        return data;
    } 

    public void setData(List<TextCheckDataStructure> data) {
        this.data = data; 
    } 

}
