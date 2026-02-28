package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AsrTextVoiceStructure {

    @Label("1：通用模型。2：多模型")
    public String type;

    @Label("文件地址")
    public String fileUrl;

    @Label("多模型转写")
    public String content;

    @Label("模型id")
    public String engineId;

    @Label("文件名称")
    public String filename;

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
    } 

    public String getFileUrl() {
        return fileUrl;
    } 

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl; 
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

    public String getFilename() {
        return filename;
    } 

    public void setFilename(String filename) {
        this.filename = filename; 
    } 

}
