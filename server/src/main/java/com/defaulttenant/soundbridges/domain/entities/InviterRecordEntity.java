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
public class InviterRecordEntity {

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

    @Label("邀请人用户id(发起人)")
    public String inviterUserId;

    @Label("受邀人用户id")
    public String inviteeUserId;

    @Label("邀请码")
    public String code;

    @Label("是否认证领奖(受邀人认证通过并领奖)")
    public Boolean isAnthClaim = false;

    @Label("阶段一结果(20字跟读)-生成奖励")
    public Boolean phaseOneResults;

    @Label("阶段一领取(20字跟读)-领取奖励")
    public Boolean phaseOneClaim;

    @Label("阶段二结果(70字跟读)")
    public Boolean phaseTwoResults;

    @Label("阶段二领取(70字跟读)")
    public Boolean phaseTwoClaim;

    @Label("阶段三结果(170字跟读)")
    public Boolean phaseThreeResults;

    @Label("阶段三领取(170字跟读)")
    public Boolean phaseThreeClaim;

    @Label("新春活动阶段一id")
    public String phaseOneId;

    @Label("新春活动阶段二id")
    public String phaseTwoId;

    @Label("新春活动阶段三id")
    public String phaseThreeId;

    @Label("任务id")
    public Long taskId;

    @Label("分享结果")
    public Boolean phaseFourResults;

    @Label("分享领取")
    public Boolean phaseFourIdClaim;

    @Label("分享任务id")
    public Long phaseTaskId;

    @Label("是否目标上限人员")
    public Boolean isUpperLimit = false;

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

    public String getInviterUserId() {
        return inviterUserId;
    } 

    public void setInviterUserId(String inviterUserId) {
        this.inviterUserId = inviterUserId; 
    } 

    public String getInviteeUserId() {
        return inviteeUserId;
    } 

    public void setInviteeUserId(String inviteeUserId) {
        this.inviteeUserId = inviteeUserId; 
    } 

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public Boolean getIsAnthClaim() {
        return isAnthClaim;
    } 

    public void setIsAnthClaim(Boolean isAnthClaim) {
        this.isAnthClaim = isAnthClaim; 
    } 

    public Boolean getPhaseOneResults() {
        return phaseOneResults;
    } 

    public void setPhaseOneResults(Boolean phaseOneResults) {
        this.phaseOneResults = phaseOneResults; 
    } 

    public Boolean getPhaseOneClaim() {
        return phaseOneClaim;
    } 

    public void setPhaseOneClaim(Boolean phaseOneClaim) {
        this.phaseOneClaim = phaseOneClaim; 
    } 

    public Boolean getPhaseTwoResults() {
        return phaseTwoResults;
    } 

    public void setPhaseTwoResults(Boolean phaseTwoResults) {
        this.phaseTwoResults = phaseTwoResults; 
    } 

    public Boolean getPhaseTwoClaim() {
        return phaseTwoClaim;
    } 

    public void setPhaseTwoClaim(Boolean phaseTwoClaim) {
        this.phaseTwoClaim = phaseTwoClaim; 
    } 

    public Boolean getPhaseThreeResults() {
        return phaseThreeResults;
    } 

    public void setPhaseThreeResults(Boolean phaseThreeResults) {
        this.phaseThreeResults = phaseThreeResults; 
    } 

    public Boolean getPhaseThreeClaim() {
        return phaseThreeClaim;
    } 

    public void setPhaseThreeClaim(Boolean phaseThreeClaim) {
        this.phaseThreeClaim = phaseThreeClaim; 
    } 

    public String getPhaseOneId() {
        return phaseOneId;
    } 

    public void setPhaseOneId(String phaseOneId) {
        this.phaseOneId = phaseOneId; 
    } 

    public String getPhaseTwoId() {
        return phaseTwoId;
    } 

    public void setPhaseTwoId(String phaseTwoId) {
        this.phaseTwoId = phaseTwoId; 
    } 

    public String getPhaseThreeId() {
        return phaseThreeId;
    } 

    public void setPhaseThreeId(String phaseThreeId) {
        this.phaseThreeId = phaseThreeId; 
    } 

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

    public Boolean getPhaseFourResults() {
        return phaseFourResults;
    } 

    public void setPhaseFourResults(Boolean phaseFourResults) {
        this.phaseFourResults = phaseFourResults; 
    } 

    public Boolean getPhaseFourIdClaim() {
        return phaseFourIdClaim;
    } 

    public void setPhaseFourIdClaim(Boolean phaseFourIdClaim) {
        this.phaseFourIdClaim = phaseFourIdClaim; 
    } 

    public Long getPhaseTaskId() {
        return phaseTaskId;
    } 

    public void setPhaseTaskId(Long phaseTaskId) {
        this.phaseTaskId = phaseTaskId; 
    } 

    public Boolean getIsUpperLimit() {
        return isUpperLimit;
    } 

    public void setIsUpperLimit(Boolean isUpperLimit) {
        this.isUpperLimit = isUpperLimit; 
    } 

}
