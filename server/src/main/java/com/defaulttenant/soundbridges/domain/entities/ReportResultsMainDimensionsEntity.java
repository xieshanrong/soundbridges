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
public class ReportResultsMainDimensionsEntity {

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

    @Label("报告结果主表id")
    public Long reportResultsMainId;

    @Label("正常发音的音节数量")
    public Long normal_count;

    @Label("正常发音的平均综合得分（0.0-1.0）")
    public BigDecimal normal_avg_score;

    @Label("变形发音的音节数量")
    public Long deformation_count;

    @Label("变形发音的平均综合得分（0.0-1.0）")
    public BigDecimal deformation_avg_score;

    @Label("问题占比，即变形发音数量占总数的比例（0.0-1.0）")
    public BigDecimal problem_ratio;

    @Label("排序")
    public String sort;

    @Label("维度信息")
    public String dimension;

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

    public Long getNormal_count() {
        return normal_count;
    } 

    public void setNormal_count(Long normal_count) {
        this.normal_count = normal_count; 
    } 

    public BigDecimal getNormal_avg_score() {
        return normal_avg_score;
    } 

    public void setNormal_avg_score(BigDecimal normal_avg_score) {
        this.normal_avg_score = normal_avg_score; 
    } 

    public Long getDeformation_count() {
        return deformation_count;
    } 

    public void setDeformation_count(Long deformation_count) {
        this.deformation_count = deformation_count; 
    } 

    public BigDecimal getDeformation_avg_score() {
        return deformation_avg_score;
    } 

    public void setDeformation_avg_score(BigDecimal deformation_avg_score) {
        this.deformation_avg_score = deformation_avg_score; 
    } 

    public BigDecimal getProblem_ratio() {
        return problem_ratio;
    } 

    public void setProblem_ratio(BigDecimal problem_ratio) {
        this.problem_ratio = problem_ratio; 
    } 

    public String getSort() {
        return sort;
    } 

    public void setSort(String sort) {
        this.sort = sort; 
    } 

    public String getDimension() {
        return dimension;
    } 

    public void setDimension(String dimension) {
        this.dimension = dimension; 
    } 

}
