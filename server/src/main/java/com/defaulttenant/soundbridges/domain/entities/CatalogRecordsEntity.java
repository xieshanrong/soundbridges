package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CatalogRecordsEntity {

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

    @Label("目录名称")
    public String name;

    @Label("父目录ID")
    public Long parentId;

    @Label("完整路径")
    public String fullPath;

    @Label("目录级别")
    public Long level;

    @Label("模块名称")
    public String moduleName;

    @Label("userId")
    public String userId;

    @Label("云盘父目录ID")
    public String cloudDiskParentId;

    @Label("目录ID")
    public String catalogId;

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

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public Long getParentId() {
        return parentId;
    } 

    public void setParentId(Long parentId) {
        this.parentId = parentId; 
    } 

    public String getFullPath() {
        return fullPath;
    } 

    public void setFullPath(String fullPath) {
        this.fullPath = fullPath; 
    } 

    public Long getLevel() {
        return level;
    } 

    public void setLevel(Long level) {
        this.level = level; 
    } 

    public String getModuleName() {
        return moduleName;
    } 

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getCloudDiskParentId() {
        return cloudDiskParentId;
    } 

    public void setCloudDiskParentId(String cloudDiskParentId) {
        this.cloudDiskParentId = cloudDiskParentId; 
    } 

    public String getCatalogId() {
        return catalogId;
    } 

    public void setCatalogId(String catalogId) {
        this.catalogId = catalogId; 
    } 

}
