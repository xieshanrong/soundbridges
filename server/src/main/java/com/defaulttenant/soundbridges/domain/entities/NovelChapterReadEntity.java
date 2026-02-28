package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.IsReadEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class NovelChapterReadEntity {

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

    @Label("用户id")
    public String userId;

    @Label("小说章节id")
    public Long novelChaptersId;

    @Label("已读当前节点")
    public Long readNode;

    @Label("是否全部")
    public IsReadEnumEnum isReadAll;

    @Label("是否跟读")
    public IsReadEnumEnum isShadowing;

    @Label("录制次数")
    public Long frequency = 0L;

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

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public Long getNovelChaptersId() {
        return novelChaptersId;
    } 

    public void setNovelChaptersId(Long novelChaptersId) {
        this.novelChaptersId = novelChaptersId; 
    } 

    public Long getReadNode() {
        return readNode;
    } 

    public void setReadNode(Long readNode) {
        this.readNode = readNode; 
    } 

    public IsReadEnumEnum getIsReadAll() {
        return isReadAll;
    } 

    public void setIsReadAll(IsReadEnumEnum isReadAll) {
        this.isReadAll = isReadAll; 
    } 

    public IsReadEnumEnum getIsShadowing() {
        return isShadowing;
    } 

    public void setIsShadowing(IsReadEnumEnum isShadowing) {
        this.isShadowing = isShadowing; 
    } 

    public Long getFrequency() {
        return frequency;
    } 

    public void setFrequency(Long frequency) {
        this.frequency = frequency; 
    } 

}
