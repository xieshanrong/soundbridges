package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityPropertyStructure; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class LCAPEntityMeta {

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

    @Label("实体名")
    public String entityName;

    @Label("实体的表名")
    public String tableName;

    @Label("实体的描述")
    public String entityDescription;

    @Label("属性列表")
    public List<EntityPropertyStructure> properties = new ArrayList<>();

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

    public String getEntityName() {
        return entityName;
    } 

    public void setEntityName(String entityName) {
        this.entityName = entityName; 
    } 

    public String getTableName() {
        return tableName;
    } 

    public void setTableName(String tableName) {
        this.tableName = tableName; 
    } 

    public String getEntityDescription() {
        return entityDescription;
    } 

    public void setEntityDescription(String entityDescription) {
        this.entityDescription = entityDescription; 
    } 

    public List<EntityPropertyStructure> getProperties() {
        return properties;
    } 

    public void setProperties(List<EntityPropertyStructure> properties) {
        this.properties = properties; 
    } 

}
