package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.ActivityResourceTypesEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ActivityResourceAllocationEntity {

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

    @Label("渠道ID")
    public String channelCode;

    @Label("子渠道ID")
    @NotNull
    public String subChannelCode;

    @Label("销售品ID")
    @NotNull
    public String salesId;

    @Label("销售品名称")
    @NotNull
    public String salesName;

    @Label("价格")
    @NotNull
    public String amount;

    @Label("营销活动编码")
    @NotNull
    public String marketingCode;

    @Label("组合产品ID")
    @NotNull
    public String prodId;

    @Label("组合产品名称")
    @NotNull
    public String prodName;

    @Label("是否使用 1：是 0：否")
    @NotNull
    public IsUseEnumEnum isUse = IsUseEnumEnum.FIELD_0;

    @Label("有效开始时间")
    @NotNull
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime startTime;

    @Label("有效结束时间")
    @NotNull
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime endTime;

    @Label("资源类型")
    @NotNull
    public ActivityResourceTypesEnum resourceType;

    @Label("资源名称")
    @NotNull
    public String resourceName;

    @Label("数量")
    @NotNull
    public Long quantity;

    @Label("SKU名称")
    @NotNull
    public String sKUName;

    @Label("SKUID")
    @NotNull
    public String sKUId;

    @Label("活动主题 （含子主题）")
    @NotNull
    public String eventTheme;

    @Label("剩余数量")
    @NotNull
    public Long remainingQuantity;

    @Label("放数量")
    @NotNull
    public Long issuedQuantity;

    @Label("乐观锁版本号，用于库存扣减并发控制，更新时自增1")
    @NotNull
    public Long version = 0L;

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

    public String getChannelCode() {
        return channelCode;
    } 

    public void setChannelCode(String channelCode) {
        this.channelCode = channelCode; 
    } 

    public String getSubChannelCode() {
        return subChannelCode;
    } 

    public void setSubChannelCode(String subChannelCode) {
        this.subChannelCode = subChannelCode; 
    } 

    public String getSalesId() {
        return salesId;
    } 

    public void setSalesId(String salesId) {
        this.salesId = salesId; 
    } 

    public String getSalesName() {
        return salesName;
    } 

    public void setSalesName(String salesName) {
        this.salesName = salesName; 
    } 

    public String getAmount() {
        return amount;
    } 

    public void setAmount(String amount) {
        this.amount = amount; 
    } 

    public String getMarketingCode() {
        return marketingCode;
    } 

    public void setMarketingCode(String marketingCode) {
        this.marketingCode = marketingCode; 
    } 

    public String getProdId() {
        return prodId;
    } 

    public void setProdId(String prodId) {
        this.prodId = prodId; 
    } 

    public String getProdName() {
        return prodName;
    } 

    public void setProdName(String prodName) {
        this.prodName = prodName; 
    } 

    public IsUseEnumEnum getIsUse() {
        return isUse;
    } 

    public void setIsUse(IsUseEnumEnum isUse) {
        this.isUse = isUse; 
    } 

    public ZonedDateTime getStartTime() {
        return startTime;
    } 

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime; 
    } 

    public ZonedDateTime getEndTime() {
        return endTime;
    } 

    public void setEndTime(ZonedDateTime endTime) {
        this.endTime = endTime; 
    } 

    public ActivityResourceTypesEnum getResourceType() {
        return resourceType;
    } 

    public void setResourceType(ActivityResourceTypesEnum resourceType) {
        this.resourceType = resourceType; 
    } 

    public String getResourceName() {
        return resourceName;
    } 

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName; 
    } 

    public Long getQuantity() {
        return quantity;
    } 

    public void setQuantity(Long quantity) {
        this.quantity = quantity; 
    } 

    public String getSKUName() {
        return sKUName;
    } 

    public void setSKUName(String sKUName) {
        this.sKUName = sKUName; 
    } 

    public String getSKUId() {
        return sKUId;
    } 

    public void setSKUId(String sKUId) {
        this.sKUId = sKUId; 
    } 

    public String getEventTheme() {
        return eventTheme;
    } 

    public void setEventTheme(String eventTheme) {
        this.eventTheme = eventTheme; 
    } 

    public Long getRemainingQuantity() {
        return remainingQuantity;
    } 

    public void setRemainingQuantity(Long remainingQuantity) {
        this.remainingQuantity = remainingQuantity; 
    } 

    public Long getIssuedQuantity() {
        return issuedQuantity;
    } 

    public void setIssuedQuantity(Long issuedQuantity) {
        this.issuedQuantity = issuedQuantity; 
    } 

    public Long getVersion() {
        return version;
    } 

    public void setVersion(Long version) {
        this.version = version; 
    } 

}
