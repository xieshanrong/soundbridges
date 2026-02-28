package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FollowProgressResultsDataStructure {

    @Label("跟读进度节点对象")
    public List<FollowProgressStructure> followProgressList = new ArrayList<>();

    @Label("开始数量")
    public Long startQuantity = 0L;

    @Label("结束数量")
    public Long endQuantity;

    @Label("是否解锁(解锁下一个任务-分享)")
    public String isUnlock;

    @Label("当前已读的句子数(按170的总数来)")
    public Long readNum;

    public List<FollowProgressStructure> getFollowProgressList() {
        return followProgressList;
    } 

    public void setFollowProgressList(List<FollowProgressStructure> followProgressList) {
        this.followProgressList = followProgressList; 
    } 

    public Long getStartQuantity() {
        return startQuantity;
    } 

    public void setStartQuantity(Long startQuantity) {
        this.startQuantity = startQuantity; 
    } 

    public Long getEndQuantity() {
        return endQuantity;
    } 

    public void setEndQuantity(Long endQuantity) {
        this.endQuantity = endQuantity; 
    } 

    public String getIsUnlock() {
        return isUnlock;
    } 

    public void setIsUnlock(String isUnlock) {
        this.isUnlock = isUnlock; 
    } 

    public Long getReadNum() {
        return readNum;
    } 

    public void setReadNum(Long readNum) {
        this.readNum = readNum; 
    } 

}
