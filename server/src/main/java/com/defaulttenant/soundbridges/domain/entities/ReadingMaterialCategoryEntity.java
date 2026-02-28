package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ReadingMaterialCategoryEntity {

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

    @Label("跟读材料名称")
    @NotNull
    public String materialName;

    @Label("分类")
    @NotNull
    public MaterTypeEnum category = MaterTypeEnum.FIELD_0;

    @Label("视频朗读封面")
    public String cover1;

    @Label("材料详情封面")
    public String cover2;

    @Label("全部材料封面")
    public String cover3;

    @Label("自定义的创建人uid(拥有人的数据)")
    public String createUserId;

    @Label("任务材料配置id")
    public Long materialConfigId;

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

    public String getMaterialName() {
        return materialName;
    } 

    public void setMaterialName(String materialName) {
        this.materialName = materialName; 
    } 

    public MaterTypeEnum getCategory() {
        return category;
    } 

    public void setCategory(MaterTypeEnum category) {
        this.category = category; 
    } 

    public String getCover1() {
        return cover1;
    } 

    public void setCover1(String cover1) {
        this.cover1 = cover1; 
    } 

    public String getCover2() {
        return cover2;
    } 

    public void setCover2(String cover2) {
        this.cover2 = cover2; 
    } 

    public String getCover3() {
        return cover3;
    } 

    public void setCover3(String cover3) {
        this.cover3 = cover3; 
    } 

    public String getCreateUserId() {
        return createUserId;
    } 

    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId; 
    } 

    public Long getMaterialConfigId() {
        return materialConfigId;
    } 

    public void setMaterialConfigId(Long materialConfigId) {
        this.materialConfigId = materialConfigId; 
    } 

}
