package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.BtnShowEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AgreementEntity {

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

    @Label("用户协议")
    public String userAgent;

    @Label("隐私协议")
    public String privacyAgreement;

    @Label("隐私协议摘要")
    public String privacyAbstract;

    @Label("个人信息明细清单")
    public String personalInformationList;

    @Label("第三方信息共享清单")
    public String thirdPartyInformationList;

    @Label("音视频按钮控制")
    public BtnShowEnumEnum btnVideoOrAudio = BtnShowEnumEnum.FIELD_1;

    @Label("儿童隐私政策")
    public String childrenPrivacy;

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

    public String getUserAgent() {
        return userAgent;
    } 

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent; 
    } 

    public String getPrivacyAgreement() {
        return privacyAgreement;
    } 

    public void setPrivacyAgreement(String privacyAgreement) {
        this.privacyAgreement = privacyAgreement; 
    } 

    public String getPrivacyAbstract() {
        return privacyAbstract;
    } 

    public void setPrivacyAbstract(String privacyAbstract) {
        this.privacyAbstract = privacyAbstract; 
    } 

    public String getPersonalInformationList() {
        return personalInformationList;
    } 

    public void setPersonalInformationList(String personalInformationList) {
        this.personalInformationList = personalInformationList; 
    } 

    public String getThirdPartyInformationList() {
        return thirdPartyInformationList;
    } 

    public void setThirdPartyInformationList(String thirdPartyInformationList) {
        this.thirdPartyInformationList = thirdPartyInformationList; 
    } 

    public BtnShowEnumEnum getBtnVideoOrAudio() {
        return btnVideoOrAudio;
    } 

    public void setBtnVideoOrAudio(BtnShowEnumEnum btnVideoOrAudio) {
        this.btnVideoOrAudio = btnVideoOrAudio; 
    } 

    public String getChildrenPrivacy() {
        return childrenPrivacy;
    } 

    public void setChildrenPrivacy(String childrenPrivacy) {
        this.childrenPrivacy = childrenPrivacy; 
    } 

}
