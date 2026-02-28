package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.ActicityStatisticsTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.LocalDate; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ActivityStatisticsEntity {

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

    @Label("统计日期")
    @JsonFormat(pattern = DateTimeFormatConfiguration.LOCAL_DATE_FORMAT)
    public LocalDate statisticDate;

    @Label("统计数据起始时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime statisticsBeginTime;

    @Label("统计数据结束时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime statisticsEndTime;

    @Label("参与活动用户数")
    public Long activityParticipantNum;

    @Label("跟读20句-完成用户数")
    public Long completedNum20;

    @Label("下发20句-8元奖励次数")
    public Long rewardsIssuedCount8;

    @Label("跟读70句-完成用户数")
    public Long completedNum70;

    @Label("下发70句-20元奖励次数")
    public Long rewardsIssuedCount20;

    @Label("跟读170句-完成用户数")
    public Long completedNum170;

    @Label("下发170句-40元奖励次数")
    public Long rewardsIssuedCount40;

    @Label("开始训练模型人数")
    public Long modelTrainingStartNum;

    @Label("模型训练完成人数")
    public Long modelTrainingCompletedNum;

    @Label("解锁任务二用户数")
    public Long taskOnlockNum2;

    @Label("完成任务二用户数")
    public Long taskCompletedNum2;

    @Label("下发任务二奖励金数量")
    public Long taskRewardIssuedCount2;

    @Label("祝福语总生成人数")
    public Long blessingGenerationUserNum;

    @Label("祝福语总生成次数")
    public Long blessingGenerationCount;

    @Label("祝福语分享人数（去重）")
    public Long blessingShareUserNum;

    @Label("祝福语总分享次数")
    public Long blessingShareCount;

    @Label("祝福语-总查看次数")
    public Long blessingCheckCount;

    @Label("发出邀请的用户数")
    public Long inviterUserNum;

    @Label("用户发出邀请的次数")
    public Long invitationSentCount;

    @Label("通过邀请卡片进来注册成功的新用户总数")
    public Long inviterRegisteredNum;

    @Label("被邀请人处于「未完成」状态的数量")
    public Long inviterUnfinishedNum;

    @Label("被邀请人处于「已完成」状态的数量")
    public Long inviterFinishedNum;

    @Label("邀请人-10元奖励下发数量")
    public Long inviterRewardCount10;

    @Label("活动统计类型")
    public ActicityStatisticsTypeEnum activityStatisticsType;

    @Label("祝福语-模版1生成次数")
    public Long blessingTempGenerateCount1;

    @Label("祝福语-模版1分享次数")
    public Long blessingTempShareCount1;

    @Label("祝福语-模版2生成次数")
    public Long blessingTempGenerateCount2;

    @Label("祝福语-模版2分享次数")
    public Long blessingTempShareCount2;

    @Label("祝福语-模版3生成次数")
    public Long blessingTempGenerateCount3;

    @Label("祝福语-模版3分享次数")
    public Long blessingTempShareCount3;

    @Label("祝福语-模版4生成次数")
    public Long blessingTempGenerateCoun4;

    @Label("祝福语-模版4分享次数")
    public Long blessingTempShareCount4;

    @Label("祝福语-模版5生成次数")
    public Long blessingTempGenerateCount5;

    @Label("祝福语-模版5分享次数")
    public Long blessingTempShareCount5;

    @Label("祝福语-模版6生成次数")
    public Long blessingTempGenerateCount6;

    @Label("祝福语-模版6分享次数")
    public Long blessingTempShareCount6;

    @Label("祝福语-模版7生成次数")
    public Long blessingTempGenerateCount7;

    @Label("祝福语-模版7分享次数")
    public Long blessingTempShareCount7;

    @Label("祝福语-模版8生成次数")
    public Long blessingTempGenerateCount8;

    @Label("祝福语-模版8分享次数")
    public Long blessingTempShareCount8;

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

    public LocalDate getStatisticDate() {
        return statisticDate;
    } 

    public void setStatisticDate(LocalDate statisticDate) {
        this.statisticDate = statisticDate; 
    } 

    public ZonedDateTime getStatisticsBeginTime() {
        return statisticsBeginTime;
    } 

    public void setStatisticsBeginTime(ZonedDateTime statisticsBeginTime) {
        this.statisticsBeginTime = statisticsBeginTime; 
    } 

    public ZonedDateTime getStatisticsEndTime() {
        return statisticsEndTime;
    } 

    public void setStatisticsEndTime(ZonedDateTime statisticsEndTime) {
        this.statisticsEndTime = statisticsEndTime; 
    } 

    public Long getActivityParticipantNum() {
        return activityParticipantNum;
    } 

    public void setActivityParticipantNum(Long activityParticipantNum) {
        this.activityParticipantNum = activityParticipantNum; 
    } 

    public Long getCompletedNum20() {
        return completedNum20;
    } 

    public void setCompletedNum20(Long completedNum20) {
        this.completedNum20 = completedNum20; 
    } 

    public Long getRewardsIssuedCount8() {
        return rewardsIssuedCount8;
    } 

    public void setRewardsIssuedCount8(Long rewardsIssuedCount8) {
        this.rewardsIssuedCount8 = rewardsIssuedCount8; 
    } 

    public Long getCompletedNum70() {
        return completedNum70;
    } 

    public void setCompletedNum70(Long completedNum70) {
        this.completedNum70 = completedNum70; 
    } 

    public Long getRewardsIssuedCount20() {
        return rewardsIssuedCount20;
    } 

    public void setRewardsIssuedCount20(Long rewardsIssuedCount20) {
        this.rewardsIssuedCount20 = rewardsIssuedCount20; 
    } 

    public Long getCompletedNum170() {
        return completedNum170;
    } 

    public void setCompletedNum170(Long completedNum170) {
        this.completedNum170 = completedNum170; 
    } 

    public Long getRewardsIssuedCount40() {
        return rewardsIssuedCount40;
    } 

    public void setRewardsIssuedCount40(Long rewardsIssuedCount40) {
        this.rewardsIssuedCount40 = rewardsIssuedCount40; 
    } 

    public Long getModelTrainingStartNum() {
        return modelTrainingStartNum;
    } 

    public void setModelTrainingStartNum(Long modelTrainingStartNum) {
        this.modelTrainingStartNum = modelTrainingStartNum; 
    } 

    public Long getModelTrainingCompletedNum() {
        return modelTrainingCompletedNum;
    } 

    public void setModelTrainingCompletedNum(Long modelTrainingCompletedNum) {
        this.modelTrainingCompletedNum = modelTrainingCompletedNum; 
    } 

    public Long getTaskOnlockNum2() {
        return taskOnlockNum2;
    } 

    public void setTaskOnlockNum2(Long taskOnlockNum2) {
        this.taskOnlockNum2 = taskOnlockNum2; 
    } 

    public Long getTaskCompletedNum2() {
        return taskCompletedNum2;
    } 

    public void setTaskCompletedNum2(Long taskCompletedNum2) {
        this.taskCompletedNum2 = taskCompletedNum2; 
    } 

    public Long getTaskRewardIssuedCount2() {
        return taskRewardIssuedCount2;
    } 

    public void setTaskRewardIssuedCount2(Long taskRewardIssuedCount2) {
        this.taskRewardIssuedCount2 = taskRewardIssuedCount2; 
    } 

    public Long getBlessingGenerationUserNum() {
        return blessingGenerationUserNum;
    } 

    public void setBlessingGenerationUserNum(Long blessingGenerationUserNum) {
        this.blessingGenerationUserNum = blessingGenerationUserNum; 
    } 

    public Long getBlessingGenerationCount() {
        return blessingGenerationCount;
    } 

    public void setBlessingGenerationCount(Long blessingGenerationCount) {
        this.blessingGenerationCount = blessingGenerationCount; 
    } 

    public Long getBlessingShareUserNum() {
        return blessingShareUserNum;
    } 

    public void setBlessingShareUserNum(Long blessingShareUserNum) {
        this.blessingShareUserNum = blessingShareUserNum; 
    } 

    public Long getBlessingShareCount() {
        return blessingShareCount;
    } 

    public void setBlessingShareCount(Long blessingShareCount) {
        this.blessingShareCount = blessingShareCount; 
    } 

    public Long getBlessingCheckCount() {
        return blessingCheckCount;
    } 

    public void setBlessingCheckCount(Long blessingCheckCount) {
        this.blessingCheckCount = blessingCheckCount; 
    } 

    public Long getInviterUserNum() {
        return inviterUserNum;
    } 

    public void setInviterUserNum(Long inviterUserNum) {
        this.inviterUserNum = inviterUserNum; 
    } 

    public Long getInvitationSentCount() {
        return invitationSentCount;
    } 

    public void setInvitationSentCount(Long invitationSentCount) {
        this.invitationSentCount = invitationSentCount; 
    } 

    public Long getInviterRegisteredNum() {
        return inviterRegisteredNum;
    } 

    public void setInviterRegisteredNum(Long inviterRegisteredNum) {
        this.inviterRegisteredNum = inviterRegisteredNum; 
    } 

    public Long getInviterUnfinishedNum() {
        return inviterUnfinishedNum;
    } 

    public void setInviterUnfinishedNum(Long inviterUnfinishedNum) {
        this.inviterUnfinishedNum = inviterUnfinishedNum; 
    } 

    public Long getInviterFinishedNum() {
        return inviterFinishedNum;
    } 

    public void setInviterFinishedNum(Long inviterFinishedNum) {
        this.inviterFinishedNum = inviterFinishedNum; 
    } 

    public Long getInviterRewardCount10() {
        return inviterRewardCount10;
    } 

    public void setInviterRewardCount10(Long inviterRewardCount10) {
        this.inviterRewardCount10 = inviterRewardCount10; 
    } 

    public ActicityStatisticsTypeEnum getActivityStatisticsType() {
        return activityStatisticsType;
    } 

    public void setActivityStatisticsType(ActicityStatisticsTypeEnum activityStatisticsType) {
        this.activityStatisticsType = activityStatisticsType; 
    } 

    public Long getBlessingTempGenerateCount1() {
        return blessingTempGenerateCount1;
    } 

    public void setBlessingTempGenerateCount1(Long blessingTempGenerateCount1) {
        this.blessingTempGenerateCount1 = blessingTempGenerateCount1; 
    } 

    public Long getBlessingTempShareCount1() {
        return blessingTempShareCount1;
    } 

    public void setBlessingTempShareCount1(Long blessingTempShareCount1) {
        this.blessingTempShareCount1 = blessingTempShareCount1; 
    } 

    public Long getBlessingTempGenerateCount2() {
        return blessingTempGenerateCount2;
    } 

    public void setBlessingTempGenerateCount2(Long blessingTempGenerateCount2) {
        this.blessingTempGenerateCount2 = blessingTempGenerateCount2; 
    } 

    public Long getBlessingTempShareCount2() {
        return blessingTempShareCount2;
    } 

    public void setBlessingTempShareCount2(Long blessingTempShareCount2) {
        this.blessingTempShareCount2 = blessingTempShareCount2; 
    } 

    public Long getBlessingTempGenerateCount3() {
        return blessingTempGenerateCount3;
    } 

    public void setBlessingTempGenerateCount3(Long blessingTempGenerateCount3) {
        this.blessingTempGenerateCount3 = blessingTempGenerateCount3; 
    } 

    public Long getBlessingTempShareCount3() {
        return blessingTempShareCount3;
    } 

    public void setBlessingTempShareCount3(Long blessingTempShareCount3) {
        this.blessingTempShareCount3 = blessingTempShareCount3; 
    } 

    public Long getBlessingTempGenerateCoun4() {
        return blessingTempGenerateCoun4;
    } 

    public void setBlessingTempGenerateCoun4(Long blessingTempGenerateCoun4) {
        this.blessingTempGenerateCoun4 = blessingTempGenerateCoun4; 
    } 

    public Long getBlessingTempShareCount4() {
        return blessingTempShareCount4;
    } 

    public void setBlessingTempShareCount4(Long blessingTempShareCount4) {
        this.blessingTempShareCount4 = blessingTempShareCount4; 
    } 

    public Long getBlessingTempGenerateCount5() {
        return blessingTempGenerateCount5;
    } 

    public void setBlessingTempGenerateCount5(Long blessingTempGenerateCount5) {
        this.blessingTempGenerateCount5 = blessingTempGenerateCount5; 
    } 

    public Long getBlessingTempShareCount5() {
        return blessingTempShareCount5;
    } 

    public void setBlessingTempShareCount5(Long blessingTempShareCount5) {
        this.blessingTempShareCount5 = blessingTempShareCount5; 
    } 

    public Long getBlessingTempGenerateCount6() {
        return blessingTempGenerateCount6;
    } 

    public void setBlessingTempGenerateCount6(Long blessingTempGenerateCount6) {
        this.blessingTempGenerateCount6 = blessingTempGenerateCount6; 
    } 

    public Long getBlessingTempShareCount6() {
        return blessingTempShareCount6;
    } 

    public void setBlessingTempShareCount6(Long blessingTempShareCount6) {
        this.blessingTempShareCount6 = blessingTempShareCount6; 
    } 

    public Long getBlessingTempGenerateCount7() {
        return blessingTempGenerateCount7;
    } 

    public void setBlessingTempGenerateCount7(Long blessingTempGenerateCount7) {
        this.blessingTempGenerateCount7 = blessingTempGenerateCount7; 
    } 

    public Long getBlessingTempShareCount7() {
        return blessingTempShareCount7;
    } 

    public void setBlessingTempShareCount7(Long blessingTempShareCount7) {
        this.blessingTempShareCount7 = blessingTempShareCount7; 
    } 

    public Long getBlessingTempGenerateCount8() {
        return blessingTempGenerateCount8;
    } 

    public void setBlessingTempGenerateCount8(Long blessingTempGenerateCount8) {
        this.blessingTempGenerateCount8 = blessingTempGenerateCount8; 
    } 

    public Long getBlessingTempShareCount8() {
        return blessingTempShareCount8;
    } 

    public void setBlessingTempShareCount8(Long blessingTempShareCount8) {
        this.blessingTempShareCount8 = blessingTempShareCount8; 
    } 

}
