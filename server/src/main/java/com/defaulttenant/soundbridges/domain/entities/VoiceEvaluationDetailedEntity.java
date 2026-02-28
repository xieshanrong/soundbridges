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
public class VoiceEvaluationDetailedEntity {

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

    @Label("目标汉字。")
    public String pychar;

    @Label("目标声母。")
    public String targetInitial;

    @Label("目标声母的置信度得分。")
    public BigDecimal targetInitialScore;

    @Label("目标韵母。")
    public String targetFinal;

    @Label("目标韵母的置信度得分。")
    public BigDecimal targetFinalScore;

    @Label("目标声调（数字 1-5）。")
    public String targetTone;

    @Label("目标声调的置信度得分。")
    public BigDecimal targetToneScore;

    @Label("实际发音识别出的声母。")
    public String predictedInitial;

    @Label("预测声母的置信度得分。")
    public BigDecimal predictedInitialScore;

    @Label("实际发音识别出的韵母。")
    public String predictedFinal;

    @Label("	预测韵母的置信度得分。")
    public BigDecimal predictedFinalScore;

    @Label("实际发音识别出的声调。")
    public String predictedTone;

    @Label("预测声调的置信度得分。")
    public BigDecimal predictedToneScore;

    @Label("声母综合得分（0.0 - 1.0）。")
    public BigDecimal initialScore;

    @Label("韵母综合得分（0.0 - 1.0）。")
    public BigDecimal finalScore;

    @Label("声调综合得分（0.0 - 1.0）。")
    public BigDecimal toneScore;

    @Label("整体综合得分（0.0 - 1.0）。")
    public BigDecimal overallScore;

    @Label("材料记录id")
    public Long readRecordId;

    @Label("用户id")
    public String userId;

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

    public String getPychar() {
        return pychar;
    } 

    public void setPychar(String pychar) {
        this.pychar = pychar; 
    } 

    public String getTargetInitial() {
        return targetInitial;
    } 

    public void setTargetInitial(String targetInitial) {
        this.targetInitial = targetInitial; 
    } 

    public BigDecimal getTargetInitialScore() {
        return targetInitialScore;
    } 

    public void setTargetInitialScore(BigDecimal targetInitialScore) {
        this.targetInitialScore = targetInitialScore; 
    } 

    public String getTargetFinal() {
        return targetFinal;
    } 

    public void setTargetFinal(String targetFinal) {
        this.targetFinal = targetFinal; 
    } 

    public BigDecimal getTargetFinalScore() {
        return targetFinalScore;
    } 

    public void setTargetFinalScore(BigDecimal targetFinalScore) {
        this.targetFinalScore = targetFinalScore; 
    } 

    public String getTargetTone() {
        return targetTone;
    } 

    public void setTargetTone(String targetTone) {
        this.targetTone = targetTone; 
    } 

    public BigDecimal getTargetToneScore() {
        return targetToneScore;
    } 

    public void setTargetToneScore(BigDecimal targetToneScore) {
        this.targetToneScore = targetToneScore; 
    } 

    public String getPredictedInitial() {
        return predictedInitial;
    } 

    public void setPredictedInitial(String predictedInitial) {
        this.predictedInitial = predictedInitial; 
    } 

    public BigDecimal getPredictedInitialScore() {
        return predictedInitialScore;
    } 

    public void setPredictedInitialScore(BigDecimal predictedInitialScore) {
        this.predictedInitialScore = predictedInitialScore; 
    } 

    public String getPredictedFinal() {
        return predictedFinal;
    } 

    public void setPredictedFinal(String predictedFinal) {
        this.predictedFinal = predictedFinal; 
    } 

    public BigDecimal getPredictedFinalScore() {
        return predictedFinalScore;
    } 

    public void setPredictedFinalScore(BigDecimal predictedFinalScore) {
        this.predictedFinalScore = predictedFinalScore; 
    } 

    public String getPredictedTone() {
        return predictedTone;
    } 

    public void setPredictedTone(String predictedTone) {
        this.predictedTone = predictedTone; 
    } 

    public BigDecimal getPredictedToneScore() {
        return predictedToneScore;
    } 

    public void setPredictedToneScore(BigDecimal predictedToneScore) {
        this.predictedToneScore = predictedToneScore; 
    } 

    public BigDecimal getInitialScore() {
        return initialScore;
    } 

    public void setInitialScore(BigDecimal initialScore) {
        this.initialScore = initialScore; 
    } 

    public BigDecimal getFinalScore() {
        return finalScore;
    } 

    public void setFinalScore(BigDecimal finalScore) {
        this.finalScore = finalScore; 
    } 

    public BigDecimal getToneScore() {
        return toneScore;
    } 

    public void setToneScore(BigDecimal toneScore) {
        this.toneScore = toneScore; 
    } 

    public BigDecimal getOverallScore() {
        return overallScore;
    } 

    public void setOverallScore(BigDecimal overallScore) {
        this.overallScore = overallScore; 
    } 

    public Long getReadRecordId() {
        return readRecordId;
    } 

    public void setReadRecordId(Long readRecordId) {
        this.readRecordId = readRecordId; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

}
