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
public class SysDictItemEntity {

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

    @Label("用户id记录操作人")
    public String userId;

    @Label("字典分组表id")
    @NotNull
    public Long dictGroupId;

    @Label("字典标识（分组内唯一）")
    @NotNull
    public String dict_code;

    @Label("字典")
    @NotNull
    public String dict_value;

    @Label("字典说明")
    public String dict_remark;

    @Label("排序")
    public Long sort;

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

    public Long getDictGroupId() {
        return dictGroupId;
    } 

    public void setDictGroupId(Long dictGroupId) {
        this.dictGroupId = dictGroupId; 
    } 

    public String getDict_code() {
        return dict_code;
    } 

    public void setDict_code(String dict_code) {
        this.dict_code = dict_code; 
    } 

    public String getDict_value() {
        return dict_value;
    } 

    public void setDict_value(String dict_value) {
        this.dict_value = dict_value; 
    } 

    public String getDict_remark() {
        return dict_remark;
    } 

    public void setDict_remark(String dict_remark) {
        this.dict_remark = dict_remark; 
    } 

    public Long getSort() {
        return sort;
    } 

    public void setSort(Long sort) {
        this.sort = sort; 
    } 

}
