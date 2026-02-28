package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.math.BigDecimal; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ReportResultsMainWorstCasesEntity {

    @Label("主键")
    @NotNull
    public Long id;

    @Label("创建时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime createdTime;

    @Label("更新时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime updatedTime;

    @Label("创建者")
    public String createdBy;

    @Label("更新者")
    public String updatedBy;

    @Label("报告结果表主表id")
    public Long reportResultsMainId;

    @Label("问题维度（如\"发音位置\"、\"鼻音\"、\"送气\"等）")
    public String dimension;

    @Label("问题详细描述，说明目标发音到识别发音的转变")
    public String description;

    @Label("综合得分（0.0-1.0，越低表示问题越严重）")
    public BigDecimal score;

    @Label("问题音节对应的汉字")
    public String char1;

    @Label("目标发音的声韵母信息")
    public String target;

    @Label("识别结果的声韵母信息")
    public String recognized;

    @Label("音频文件的完整路径")
    public String file1;

    @Label("原始评测目标文本")
    public String text;

    @Label("实际识别的文本")
    public String recognized_text;

    @Label("该音节在文本中的位置索引")
    public Long char_index;

    @Label("音频测试结果id")
    public Long voiceEvaluationDetailedId;

    @Label("问题详细描述，AI接口返回")
    public String descriptionAI;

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

    public ZonedDateTime getUpdatedTime() {
        return updatedTime;
    } 

    public void setUpdatedTime(ZonedDateTime updatedTime) {
        this.updatedTime = updatedTime; 
    } 

    public String getCreatedBy() {
        return createdBy;
    } 

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy; 
    } 

    public String getUpdatedBy() {
        return updatedBy;
    } 

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy; 
    } 

    public Long getReportResultsMainId() {
        return reportResultsMainId;
    } 

    public void setReportResultsMainId(Long reportResultsMainId) {
        this.reportResultsMainId = reportResultsMainId; 
    } 

    public String getDimension() {
        return dimension;
    } 

    public void setDimension(String dimension) {
        this.dimension = dimension; 
    } 

    public String getDescription() {
        return description;
    } 

    public void setDescription(String description) {
        this.description = description; 
    } 

    public BigDecimal getScore() {
        return score;
    } 

    public void setScore(BigDecimal score) {
        this.score = score; 
    } 

    public String getChar1() {
        return char1;
    } 

    public void setChar1(String char1) {
        this.char1 = char1; 
    } 

    public String getTarget() {
        return target;
    } 

    public void setTarget(String target) {
        this.target = target; 
    } 

    public String getRecognized() {
        return recognized;
    } 

    public void setRecognized(String recognized) {
        this.recognized = recognized; 
    } 

    public String getFile1() {
        return file1;
    } 

    public void setFile1(String file1) {
        this.file1 = file1; 
    } 

    public String getText() {
        return text;
    } 

    public void setText(String text) {
        this.text = text; 
    } 

    public String getRecognized_text() {
        return recognized_text;
    } 

    public void setRecognized_text(String recognized_text) {
        this.recognized_text = recognized_text; 
    } 

    public Long getChar_index() {
        return char_index;
    } 

    public void setChar_index(Long char_index) {
        this.char_index = char_index; 
    } 

    public Long getVoiceEvaluationDetailedId() {
        return voiceEvaluationDetailedId;
    } 

    public void setVoiceEvaluationDetailedId(Long voiceEvaluationDetailedId) {
        this.voiceEvaluationDetailedId = voiceEvaluationDetailedId; 
    } 

    public String getDescriptionAI() {
        return descriptionAI;
    } 

    public void setDescriptionAI(String descriptionAI) {
        this.descriptionAI = descriptionAI; 
    } 

}
