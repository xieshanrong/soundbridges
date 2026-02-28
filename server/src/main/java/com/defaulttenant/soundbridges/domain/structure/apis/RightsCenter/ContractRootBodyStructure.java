package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ContractRootBodyStructure {

    public String channelNo;

    public String phone;

    public String salesId;

    public String salesName;

    public String acceptTime;

    public String dealType;

    public String isPay;

    public List<ProdInfoStructure> prodInfo = new ArrayList<>();

    public String marketingCode;

    public String channelCode;

    public String getChannelNo() {
        return channelNo;
    } 

    public void setChannelNo(String channelNo) {
        this.channelNo = channelNo; 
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

    public String getAcceptTime() {
        return acceptTime;
    } 

    public void setAcceptTime(String acceptTime) {
        this.acceptTime = acceptTime; 
    } 

    public String getDealType() {
        return dealType;
    } 

    public void setDealType(String dealType) {
        this.dealType = dealType; 
    } 

    public String getIsPay() {
        return isPay;
    } 

    public void setIsPay(String isPay) {
        this.isPay = isPay; 
    } 

    public List<ProdInfoStructure> getProdInfo() {
        return prodInfo;
    } 

    public void setProdInfo(List<ProdInfoStructure> prodInfo) {
        this.prodInfo = prodInfo; 
    } 

    public String getMarketingCode() {
        return marketingCode;
    } 

    public void setMarketingCode(String marketingCode) {
        this.marketingCode = marketingCode; 
    } 

    public String getChannelCode() {
        return channelCode;
    } 

    public void setChannelCode(String channelCode) {
        this.channelCode = channelCode; 
    } 

}
