package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.DictGroupTypeEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SysDictGroupEntity {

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

    @Label("用户id:记录操作人")
    public String userId;

    @Label("字典分组编码")
    public String dictGroupCode;

    @Label("字典分组名称")
    public String dictGroupName;

    @Label("字典分组说明")
    public String dictGroupRemark;

    @Label("字典分组类型，默认：字典")
    @NotNull
    public DictGroupTypeEnumEnum dictGroupType = DictGroupTypeEnumEnum.FIELD_1;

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

    public String getDictGroupCode() {
        return dictGroupCode;
    } 

    public void setDictGroupCode(String dictGroupCode) {
        this.dictGroupCode = dictGroupCode; 
    } 

    public String getDictGroupName() {
        return dictGroupName;
    } 

    public void setDictGroupName(String dictGroupName) {
        this.dictGroupName = dictGroupName; 
    } 

    public String getDictGroupRemark() {
        return dictGroupRemark;
    } 

    public void setDictGroupRemark(String dictGroupRemark) {
        this.dictGroupRemark = dictGroupRemark; 
    } 

    public DictGroupTypeEnumEnum getDictGroupType() {
        return dictGroupType;
    } 

    public void setDictGroupType(DictGroupTypeEnumEnum dictGroupType) {
        this.dictGroupType = dictGroupType; 
    } 

}
