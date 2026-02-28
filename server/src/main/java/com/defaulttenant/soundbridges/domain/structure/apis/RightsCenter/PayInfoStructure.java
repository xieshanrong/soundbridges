package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class PayInfoStructure {

    public String payType;

    public String payWay;

    public String wxOpenid;

    public String period;

    public String periodUnit;

    public String merchantName;

    public String salesDesc;

    public String reserved1;

    public String salesURL;

    public String appId;

    public String returnUrl;

    public String payTime;

    public String payAmount;

    public String payStatus;

    public String payNo;

    public String payOrgpayOrg;

    public String getPayType() {
        return payType;
    } 

    public void setPayType(String payType) {
        this.payType = payType; 
    } 

    public String getPayWay() {
        return payWay;
    } 

    public void setPayWay(String payWay) {
        this.payWay = payWay; 
    } 

    public String getWxOpenid() {
        return wxOpenid;
    } 

    public void setWxOpenid(String wxOpenid) {
        this.wxOpenid = wxOpenid; 
    } 

    public String getPeriod() {
        return period;
    } 

    public void setPeriod(String period) {
        this.period = period; 
    } 

    public String getPeriodUnit() {
        return periodUnit;
    } 

    public void setPeriodUnit(String periodUnit) {
        this.periodUnit = periodUnit; 
    } 

    public String getMerchantName() {
        return merchantName;
    } 

    public void setMerchantName(String merchantName) {
        this.merchantName = merchantName; 
    } 

    public String getSalesDesc() {
        return salesDesc;
    } 

    public void setSalesDesc(String salesDesc) {
        this.salesDesc = salesDesc; 
    } 

    public String getReserved1() {
        return reserved1;
    } 

    public void setReserved1(String reserved1) {
        this.reserved1 = reserved1; 
    } 

    public String getSalesURL() {
        return salesURL;
    } 

    public void setSalesURL(String salesURL) {
        this.salesURL = salesURL; 
    } 

    public String getAppId() {
        return appId;
    } 

    public void setAppId(String appId) {
        this.appId = appId; 
    } 

    public String getReturnUrl() {
        return returnUrl;
    } 

    public void setReturnUrl(String returnUrl) {
        this.returnUrl = returnUrl; 
    } 

    public String getPayTime() {
        return payTime;
    } 

    public void setPayTime(String payTime) {
        this.payTime = payTime; 
    } 

    public String getPayAmount() {
        return payAmount;
    } 

    public void setPayAmount(String payAmount) {
        this.payAmount = payAmount; 
    } 

    public String getPayStatus() {
        return payStatus;
    } 

    public void setPayStatus(String payStatus) {
        this.payStatus = payStatus; 
    } 

    public String getPayNo() {
        return payNo;
    } 

    public void setPayNo(String payNo) {
        this.payNo = payNo; 
    } 

    public String getPayOrgpayOrg() {
        return payOrgpayOrg;
    } 

    public void setPayOrgpayOrg(String payOrgpayOrg) {
        this.payOrgpayOrg = payOrgpayOrg; 
    } 

}
