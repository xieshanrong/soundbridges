package com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SendMailNewStructure {

    public String timestamp;

    public String app_key;

    public String app_secret;

    public String sign_code;

    public Long app_from;

    public Long receiver_mail;

    public String title;

    public Long spnumber;

    public String serviceType;

    public String extend;

    public String businessId;

    public String uuid;

    public String msgfmt;

    public String msglevel;

    public String msgreceipt;

    public String mmsId;

    public Long onlySendType;

    public String pushUrlMark;

    public String passThroughMsg;

    public String expiredTime;

    public Long templateType;

    public Long templateId;

    public String templateVar;

    public Long yiwangTemplateType;

    public Long yiwangTemplateId;

    public String yiwangTemplateVar;

    public String getTimestamp() {
        return timestamp;
    } 

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp; 
    } 

    public String getApp_key() {
        return app_key;
    } 

    public void setApp_key(String app_key) {
        this.app_key = app_key; 
    } 

    public String getApp_secret() {
        return app_secret;
    } 

    public void setApp_secret(String app_secret) {
        this.app_secret = app_secret; 
    } 

    public String getSign_code() {
        return sign_code;
    } 

    public void setSign_code(String sign_code) {
        this.sign_code = sign_code; 
    } 

    public Long getApp_from() {
        return app_from;
    } 

    public void setApp_from(Long app_from) {
        this.app_from = app_from; 
    } 

    public Long getReceiver_mail() {
        return receiver_mail;
    } 

    public void setReceiver_mail(Long receiver_mail) {
        this.receiver_mail = receiver_mail; 
    } 

    public String getTitle() {
        return title;
    } 

    public void setTitle(String title) {
        this.title = title; 
    } 

    public Long getSpnumber() {
        return spnumber;
    } 

    public void setSpnumber(Long spnumber) {
        this.spnumber = spnumber; 
    } 

    public String getServiceType() {
        return serviceType;
    } 

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType; 
    } 

    public String getExtend() {
        return extend;
    } 

    public void setExtend(String extend) {
        this.extend = extend; 
    } 

    public String getBusinessId() {
        return businessId;
    } 

    public void setBusinessId(String businessId) {
        this.businessId = businessId; 
    } 

    public String getUuid() {
        return uuid;
    } 

    public void setUuid(String uuid) {
        this.uuid = uuid; 
    } 

    public String getMsgfmt() {
        return msgfmt;
    } 

    public void setMsgfmt(String msgfmt) {
        this.msgfmt = msgfmt; 
    } 

    public String getMsglevel() {
        return msglevel;
    } 

    public void setMsglevel(String msglevel) {
        this.msglevel = msglevel; 
    } 

    public String getMsgreceipt() {
        return msgreceipt;
    } 

    public void setMsgreceipt(String msgreceipt) {
        this.msgreceipt = msgreceipt; 
    } 

    public String getMmsId() {
        return mmsId;
    } 

    public void setMmsId(String mmsId) {
        this.mmsId = mmsId; 
    } 

    public Long getOnlySendType() {
        return onlySendType;
    } 

    public void setOnlySendType(Long onlySendType) {
        this.onlySendType = onlySendType; 
    } 

    public String getPushUrlMark() {
        return pushUrlMark;
    } 

    public void setPushUrlMark(String pushUrlMark) {
        this.pushUrlMark = pushUrlMark; 
    } 

    public String getPassThroughMsg() {
        return passThroughMsg;
    } 

    public void setPassThroughMsg(String passThroughMsg) {
        this.passThroughMsg = passThroughMsg; 
    } 

    public String getExpiredTime() {
        return expiredTime;
    } 

    public void setExpiredTime(String expiredTime) {
        this.expiredTime = expiredTime; 
    } 

    public Long getTemplateType() {
        return templateType;
    } 

    public void setTemplateType(Long templateType) {
        this.templateType = templateType; 
    } 

    public Long getTemplateId() {
        return templateId;
    } 

    public void setTemplateId(Long templateId) {
        this.templateId = templateId; 
    } 

    public String getTemplateVar() {
        return templateVar;
    } 

    public void setTemplateVar(String templateVar) {
        this.templateVar = templateVar; 
    } 

    public Long getYiwangTemplateType() {
        return yiwangTemplateType;
    } 

    public void setYiwangTemplateType(Long yiwangTemplateType) {
        this.yiwangTemplateType = yiwangTemplateType; 
    } 

    public Long getYiwangTemplateId() {
        return yiwangTemplateId;
    } 

    public void setYiwangTemplateId(Long yiwangTemplateId) {
        this.yiwangTemplateId = yiwangTemplateId; 
    } 

    public String getYiwangTemplateVar() {
        return yiwangTemplateVar;
    } 

    public void setYiwangTemplateVar(String yiwangTemplateVar) {
        this.yiwangTemplateVar = yiwangTemplateVar; 
    } 

}
