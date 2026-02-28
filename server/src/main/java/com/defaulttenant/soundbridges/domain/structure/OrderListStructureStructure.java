package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class OrderListStructureStructure {

    @Label("订单项ID")
    public String orderItemId;

    @Label("开通状态，参见订单状态代码对照表")
    public String status;

    @Label("产品ID")
    public String prodId;

    @Label("产品名称")
    public String prodName;

    @Label("SKUid")
    public String skuId;

    @Label("Sku名称")
    public String skuName;

    @Label("订单完成的时间 yyyy-MM-dd HH:mm:ss")
    public String updateTime;

    @Label("兑换码")
    public String redeemCode;

    @Label("兑换密码")
    public String exchangePassword;

    @Label("短信内容")
    public String msgContent;

    @Label("如果短信内容为券码，代表券码开始时间 yyyy-MM-dd HH:mm:ss")
    public String msgBeginTime;

    @Label("如果短信内容为券码，代表券码结束时间 yyyy-MM-dd HH:mm:ss")
    public String msgEndTime;

    public String mainStatus;

    public String orderId;

    public String quantity;

    public String salesId;

    public String salesName;

    public String serverNum;

    public String getOrderItemId() {
        return orderItemId;
    } 

    public void setOrderItemId(String orderItemId) {
        this.orderItemId = orderItemId; 
    } 

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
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

    public String getSkuId() {
        return skuId;
    } 

    public void setSkuId(String skuId) {
        this.skuId = skuId; 
    } 

    public String getSkuName() {
        return skuName;
    } 

    public void setSkuName(String skuName) {
        this.skuName = skuName; 
    } 

    public String getUpdateTime() {
        return updateTime;
    } 

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime; 
    } 

    public String getRedeemCode() {
        return redeemCode;
    } 

    public void setRedeemCode(String redeemCode) {
        this.redeemCode = redeemCode; 
    } 

    public String getExchangePassword() {
        return exchangePassword;
    } 

    public void setExchangePassword(String exchangePassword) {
        this.exchangePassword = exchangePassword; 
    } 

    public String getMsgContent() {
        return msgContent;
    } 

    public void setMsgContent(String msgContent) {
        this.msgContent = msgContent; 
    } 

    public String getMsgBeginTime() {
        return msgBeginTime;
    } 

    public void setMsgBeginTime(String msgBeginTime) {
        this.msgBeginTime = msgBeginTime; 
    } 

    public String getMsgEndTime() {
        return msgEndTime;
    } 

    public void setMsgEndTime(String msgEndTime) {
        this.msgEndTime = msgEndTime; 
    } 

    public String getMainStatus() {
        return mainStatus;
    } 

    public void setMainStatus(String mainStatus) {
        this.mainStatus = mainStatus; 
    } 

    public String getOrderId() {
        return orderId;
    } 

    public void setOrderId(String orderId) {
        this.orderId = orderId; 
    } 

    public String getQuantity() {
        return quantity;
    } 

    public void setQuantity(String quantity) {
        this.quantity = quantity; 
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

    public String getServerNum() {
        return serverNum;
    } 

    public void setServerNum(String serverNum) {
        this.serverNum = serverNum; 
    } 

}
