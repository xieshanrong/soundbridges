package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AsrRequestBodyDataStructure {

    public String filename;

    public String content;

    public String engineId;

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

    public String getEngineId() {
        return engineId;
    } 

    public void setEngineId(String engineId) {
        this.engineId = engineId; 
    } 

}
