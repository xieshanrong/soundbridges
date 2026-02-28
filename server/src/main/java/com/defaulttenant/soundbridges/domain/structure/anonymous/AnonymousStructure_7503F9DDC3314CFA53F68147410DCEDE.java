package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.IsReadEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7503F9DDC3314CFA53F68147410DCEDE {

    public Long id;

    public String content;

    public String contentRole;

    public String roleName;

    public IsReadEnumEnum isRead;

    public Long chapterId;

    public String sort;

    public String pinyin;

    public Long materialRecordFrequencyId;

    public Long frequency;

    public String userId;

    public Long recordDuration;

    public ZonedDateTime updatedTime;

    public ZonedDateTime updated_timeupdated_time;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public String getContentRole() {
        return contentRole;
    } 

    public void setContentRole(String contentRole) {
        this.contentRole = contentRole; 
    } 

    public String getRoleName() {
        return roleName;
    } 

    public void setRoleName(String roleName) {
        this.roleName = roleName; 
    } 

    public IsReadEnumEnum getIsRead() {
        return isRead;
    } 

    public void setIsRead(IsReadEnumEnum isRead) {
        this.isRead = isRead; 
    } 

    public Long getChapterId() {
        return chapterId;
    } 

    public void setChapterId(Long chapterId) {
        this.chapterId = chapterId; 
    } 

    public String getSort() {
        return sort;
    } 

    public void setSort(String sort) {
        this.sort = sort; 
    } 

    public String getPinyin() {
        return pinyin;
    } 

    public void setPinyin(String pinyin) {
        this.pinyin = pinyin; 
    } 

    public Long getMaterialRecordFrequencyId() {
        return materialRecordFrequencyId;
    } 

    public void setMaterialRecordFrequencyId(Long materialRecordFrequencyId) {
        this.materialRecordFrequencyId = materialRecordFrequencyId; 
    } 

    public Long getFrequency() {
        return frequency;
    } 

    public void setFrequency(Long frequency) {
        this.frequency = frequency; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public Long getRecordDuration() {
        return recordDuration;
    } 

    public void setRecordDuration(Long recordDuration) {
        this.recordDuration = recordDuration; 
    } 

    public ZonedDateTime getUpdatedTime() {
        return updatedTime;
    } 

    public void setUpdatedTime(ZonedDateTime updatedTime) {
        this.updatedTime = updatedTime; 
    } 

    public ZonedDateTime getUpdated_timeupdated_time() {
        return updated_timeupdated_time;
    } 

    public void setUpdated_timeupdated_time(ZonedDateTime updated_timeupdated_time) {
        this.updated_timeupdated_time = updated_timeupdated_time; 
    } 

}
