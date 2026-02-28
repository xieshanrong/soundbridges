package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class NewOrderAcceptanceBodyStructure {

    public List<ProdInfoStructure> prodInfo = new ArrayList<>();

    public List<PayInfoStructure> payInfo = new ArrayList<>();

    public String channelNo;

    public String channelCode;

    public String phone;

    public String salesId;

    public String salesName;

    public String dealType;

    public String acceptTime;

    public String clientIp;

    public String amount;

    public String isPay;

    public String token;

    public String marketingCode;

    public String vipCardId;

    public String slot;

    public List<ProdInfoStructure> getProdInfo() {
        return prodInfo;
    } 

    public void setProdInfo(List<ProdInfoStructure> prodInfo) {
        this.prodInfo = prodInfo; 
    } 

    public List<PayInfoStructure> getPayInfo() {
        return payInfo;
    } 

    public void setPayInfo(List<PayInfoStructure> payInfo) {
        this.payInfo = payInfo; 
    } 

    public String getChannelNo() {
        return channelNo;
    } 

    public void setChannelNo(String channelNo) {
        this.channelNo = channelNo; 
    } 

    public String getChannelCode() {
        return channelCode;
    } 

    public void setChannelCode(String channelCode) {
        this.channelCode = channelCode; 
    } 

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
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

    public String getDealType() {
        return dealType;
    } 

    public void setDealType(String dealType) {
        this.dealType = dealType; 
    } 

    public String getAcceptTime() {
        return acceptTime;
    } 

    public void setAcceptTime(String acceptTime) {
        this.acceptTime = acceptTime; 
    } 

    public String getClientIp() {
        return clientIp;
    } 

    public void setClientIp(String clientIp) {
        this.clientIp = clientIp; 
    } 

    public String getAmount() {
        return amount;
    } 

    public void setAmount(String amount) {
        this.amount = amount; 
    } 

    public String getIsPay() {
        return isPay;
    } 

    public void setIsPay(String isPay) {
        this.isPay = isPay; 
    } 

    public String getToken() {
        return token;
    } 

    public void setToken(String token) {
        this.token = token; 
    } 

    public String getMarketingCode() {
        return marketingCode;
    } 

    public void setMarketingCode(String marketingCode) {
        this.marketingCode = marketingCode; 
    } 

    public String getVipCardId() {
        return vipCardId;
    } 

    public void setVipCardId(String vipCardId) {
        this.vipCardId = vipCardId; 
    } 

    public String getSlot() {
        return slot;
    } 

    public void setSlot(String slot) {
        this.slot = slot; 
    } 

}
