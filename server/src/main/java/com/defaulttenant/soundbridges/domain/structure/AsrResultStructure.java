package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AsrResultStructure {

    public String filename;

    public String text;

    public String status;

    public String engineId;

    public String getFilename() {
        return filename;
    } 

    public void setFilename(String filename) {
        this.filename = filename; 
    } 

    public String getText() {
        return text;
    } 

    public void setText(String text) {
        this.text = text; 
    } 

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
    } 

    public String getEngineId() {
        return engineId;
    } 

    public void setEngineId(String engineId) {
        this.engineId = engineId; 
    } 

}
