package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.TemplateEnableEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class BlessingTemplateEntity {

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

    @Label("模板名称")
    public String templateName;

    @Label("模板封面图片URL")
    public String coverImgUrl;

    @Label("模板对应的固定祝福文案")
    public String content;

    @Label("控制模板是否对用户可见")
    public TemplateEnableEnum isEnabled = TemplateEnableEnum.FIELD_1;

    @Label("排序")
    public String sort;

    @Label("模板背景图")
    public String coverImgBgUrl;

    @Label("名称2")
    public String templateName1;

    @Label("对应小程序图片顺序")
    public String sortPageImg;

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

    public String getTemplateName() {
        return templateName;
    } 

    public void setTemplateName(String templateName) {
        this.templateName = templateName; 
    } 

    public String getCoverImgUrl() {
        return coverImgUrl;
    } 

    public void setCoverImgUrl(String coverImgUrl) {
        this.coverImgUrl = coverImgUrl; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public TemplateEnableEnum getIsEnabled() {
        return isEnabled;
    } 

    public void setIsEnabled(TemplateEnableEnum isEnabled) {
        this.isEnabled = isEnabled; 
    } 

    public String getSort() {
        return sort;
    } 

    public void setSort(String sort) {
        this.sort = sort; 
    } 

    public String getCoverImgBgUrl() {
        return coverImgBgUrl;
    } 

    public void setCoverImgBgUrl(String coverImgBgUrl) {
        this.coverImgBgUrl = coverImgBgUrl; 
    } 

    public String getTemplateName1() {
        return templateName1;
    } 

    public void setTemplateName1(String templateName1) {
        this.templateName1 = templateName1; 
    } 

    public String getSortPageImg() {
        return sortPageImg;
    } 

    public void setSortPageImg(String sortPageImg) {
        this.sortPageImg = sortPageImg; 
    } 

}
