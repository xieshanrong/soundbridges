package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.BannerTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class BannerConfigEntity {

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

    @Label("banner名称")
    public String name;

    @Label("图片地址")
    public String imageUrl;

    @Label("跳转路径")
    public String jumpPath;

    @Label("是否开启规则说明：0-关闭 1-开启")
    public IsUseEnumEnum enableRule;

    @Label("规则内容")
    public String ruleContent;

    @Label("是否开启banner宣传说明：0-关闭 1-开启")
    public IsUseEnumEnum enablePromotion;

    @Label("宣传内容")
    public String promotionContent;

    @Label("是否生效：0-失效 1-生效")
    public IsUseEnumEnum isActive;

    @Label("banner图坐标")
    public BannerTypeEnum position;

    @Label("排序值")
    public Long sortOrder;

    @Label("是否开启白名单：0-关闭 1-开启")
    public IsUseEnumEnum enableWhitelist;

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

    public String getImageUrl() {
        return imageUrl;
    } 

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl; 
    } 

    public String getJumpPath() {
        return jumpPath;
    } 

    public void setJumpPath(String jumpPath) {
        this.jumpPath = jumpPath; 
    } 

    public IsUseEnumEnum getEnableRule() {
        return enableRule;
    } 

    public void setEnableRule(IsUseEnumEnum enableRule) {
        this.enableRule = enableRule; 
    } 

    public String getRuleContent() {
        return ruleContent;
    } 

    public void setRuleContent(String ruleContent) {
        this.ruleContent = ruleContent; 
    } 

    public IsUseEnumEnum getEnablePromotion() {
        return enablePromotion;
    } 

    public void setEnablePromotion(IsUseEnumEnum enablePromotion) {
        this.enablePromotion = enablePromotion; 
    } 

    public String getPromotionContent() {
        return promotionContent;
    } 

    public void setPromotionContent(String promotionContent) {
        this.promotionContent = promotionContent; 
    } 

    public IsUseEnumEnum getIsActive() {
        return isActive;
    } 

    public void setIsActive(IsUseEnumEnum isActive) {
        this.isActive = isActive; 
    } 

    public BannerTypeEnum getPosition() {
        return position;
    } 

    public void setPosition(BannerTypeEnum position) {
        this.position = position; 
    } 

    public Long getSortOrder() {
        return sortOrder;
    } 

    public void setSortOrder(Long sortOrder) {
        this.sortOrder = sortOrder; 
    } 

    public IsUseEnumEnum getEnableWhitelist() {
        return enableWhitelist;
    } 

    public void setEnableWhitelist(IsUseEnumEnum enableWhitelist) {
        this.enableWhitelist = enableWhitelist; 
    } 

}
