package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.math.BigDecimal; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_76F5ECC44523831A3D59B902B712312B {

    public Long materialId;

    public Long frequency_id;

    public Long file_id;

    public String fileContent;

    public BigDecimal fraction;

    public String contentId;

    public String fileUrl;

    public Long getMaterialId() {
        return materialId;
    } 

    public void setMaterialId(Long materialId) {
        this.materialId = materialId; 
    } 

    public Long getFrequency_id() {
        return frequency_id;
    } 

    public void setFrequency_id(Long frequency_id) {
        this.frequency_id = frequency_id; 
    } 

    public Long getFile_id() {
        return file_id;
    } 

    public void setFile_id(Long file_id) {
        this.file_id = file_id; 
    } 

    public String getFileContent() {
        return fileContent;
    } 

    public void setFileContent(String fileContent) {
        this.fileContent = fileContent; 
    } 

    public BigDecimal getFraction() {
        return fraction;
    } 

    public void setFraction(BigDecimal fraction) {
        this.fraction = fraction; 
    } 

    public String getContentId() {
        return contentId;
    } 

    public void setContentId(String contentId) {
        this.contentId = contentId; 
    } 

    public String getFileUrl() {
        return fileUrl;
    } 

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl; 
    } 

}
