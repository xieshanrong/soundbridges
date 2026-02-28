package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.math.BigDecimal; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_841DDF0F0E5F1BED40FBB5285DC0AD7D {

    public Long id;

    public ZonedDateTime createdTime;

    public String status;

    public Long total_chars;

    public String type;

    public Long readingMaterialCategoryId;

    public String name;

    public BigDecimal reportScore;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public ZonedDateTime getCreatedTime() {
        return createdTime;
    } 

    public void setCreatedTime(ZonedDateTime createdTime) {
        this.createdTime = createdTime; 
    } 

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
    } 

    public Long getTotal_chars() {
        return total_chars;
    } 

    public void setTotal_chars(Long total_chars) {
        this.total_chars = total_chars; 
    } 

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
    } 

    public Long getReadingMaterialCategoryId() {
        return readingMaterialCategoryId;
    } 

    public void setReadingMaterialCategoryId(Long readingMaterialCategoryId) {
        this.readingMaterialCategoryId = readingMaterialCategoryId; 
    } 

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public BigDecimal getReportScore() {
        return reportScore;
    } 

    public void setReportScore(BigDecimal reportScore) {
        this.reportScore = reportScore; 
    } 

}
