package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class RecruitmentInvitationInforResultStructure {

    @Label("编码")
    public String code;

    @Label("信息")
    public String msg;

    @Label("数据集")
    public List<RecruitmentInvitationInforDataStructure> recruitmentInvitationInforList = new ArrayList<>();

    @Label("邀请注册人数")
    public Long inviteRegisterNum;

    @Label("受邀人完成任务人数")
    public Long inviteeCompleteTaskNum;

    @Label("邀请人获取奖励金额")
    public Long inviterObtainRewards;

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public List<RecruitmentInvitationInforDataStructure> getRecruitmentInvitationInforList() {
        return recruitmentInvitationInforList;
    } 

    public void setRecruitmentInvitationInforList(List<RecruitmentInvitationInforDataStructure> recruitmentInvitationInforList) {
        this.recruitmentInvitationInforList = recruitmentInvitationInforList; 
    } 

    public Long getInviteRegisterNum() {
        return inviteRegisterNum;
    } 

    public void setInviteRegisterNum(Long inviteRegisterNum) {
        this.inviteRegisterNum = inviteRegisterNum; 
    } 

    public Long getInviteeCompleteTaskNum() {
        return inviteeCompleteTaskNum;
    } 

    public void setInviteeCompleteTaskNum(Long inviteeCompleteTaskNum) {
        this.inviteeCompleteTaskNum = inviteeCompleteTaskNum; 
    } 

    public Long getInviterObtainRewards() {
        return inviterObtainRewards;
    } 

    public void setInviterObtainRewards(Long inviterObtainRewards) {
        this.inviterObtainRewards = inviterObtainRewards; 
    } 

}
