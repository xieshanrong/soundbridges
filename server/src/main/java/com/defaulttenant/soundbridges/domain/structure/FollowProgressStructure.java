package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FollowProgressStructure {

    @Label("金额")
    public String amount;

    @Label("是否领取true:领取 false:未领取")
    public Boolean isClaim = false;

    @Label("当前节点的句子数")
    public Long sentenceNum;

    @Label("是否生成奖励金记录")
    public Boolean isRecordReward = false;

    @Label("任务id-对应活动任务")
    public Long taskId;

    @Label("任务环节id-对应活动任务环节")
    public Long materialConfigId;

    @Label("跟读得材料id")
    public Long readingMaterialCategoryId;

    @Label("当前这本材料-需要重读数据id")
    public List<Long> rereadList = new ArrayList<>();

    @Label("是否合格 1：是  0：否")
    public String isQualified;

    public String getAmount() {
        return amount;
    } 

    public void setAmount(String amount) {
        this.amount = amount; 
    } 

    public Boolean getIsClaim() {
        return isClaim;
    } 

    public void setIsClaim(Boolean isClaim) {
        this.isClaim = isClaim; 
    } 

    public Long getSentenceNum() {
        return sentenceNum;
    } 

    public void setSentenceNum(Long sentenceNum) {
        this.sentenceNum = sentenceNum; 
    } 

    public Boolean getIsRecordReward() {
        return isRecordReward;
    } 

    public void setIsRecordReward(Boolean isRecordReward) {
        this.isRecordReward = isRecordReward; 
    } 

    public Long getTaskId() {
        return taskId;
    } 

    public void setTaskId(Long taskId) {
        this.taskId = taskId; 
    } 

    public Long getMaterialConfigId() {
        return materialConfigId;
    } 

    public void setMaterialConfigId(Long materialConfigId) {
        this.materialConfigId = materialConfigId; 
    } 

    public Long getReadingMaterialCategoryId() {
        return readingMaterialCategoryId;
    } 

    public void setReadingMaterialCategoryId(Long readingMaterialCategoryId) {
        this.readingMaterialCategoryId = readingMaterialCategoryId; 
    } 

    public List<Long> getRereadList() {
        return rereadList;
    } 

    public void setRereadList(List<Long> rereadList) {
        this.rereadList = rereadList; 
    } 

    public String getIsQualified() {
        return isQualified;
    } 

    public void setIsQualified(String isQualified) {
        this.isQualified = isQualified; 
    } 

}
