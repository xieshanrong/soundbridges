package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.math.BigDecimal; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E {

    public Long aid;

    public ZonedDateTime acreatedTime;

    public MaterTypeEnum category;

    public String cover1;

    public String cover2;

    public String cover3;

    public String createUserId;

    public Long materialConfigId;

    public Long bid;

    public ZonedDateTime bcreatedTime;

    public String materialName;

    public Long category_id;

    public String content;

    public String pinyin;

    public Long cid;

    public ZonedDateTime ccreatedTime;

    public Long materialId;

    public Long frequency;

    public String userId;

    public Long targetId;

    public BigDecimal highestScore;

    public String filename;

    public String scoreStatus;

    public String recognizedText;

    public Long readRecordId;

    public String reread;

    public Long getAid() {
        return aid;
    } 

    public void setAid(Long aid) {
        this.aid = aid; 
    } 

    public ZonedDateTime getAcreatedTime() {
        return acreatedTime;
    } 

    public void setAcreatedTime(ZonedDateTime acreatedTime) {
        this.acreatedTime = acreatedTime; 
    } 

    public MaterTypeEnum getCategory() {
        return category;
    } 

    public void setCategory(MaterTypeEnum category) {
        this.category = category; 
    } 

    public String getCover1() {
        return cover1;
    } 

    public void setCover1(String cover1) {
        this.cover1 = cover1; 
    } 

    public String getCover2() {
        return cover2;
    } 

    public void setCover2(String cover2) {
        this.cover2 = cover2; 
    } 

    public String getCover3() {
        return cover3;
    } 

    public void setCover3(String cover3) {
        this.cover3 = cover3; 
    } 

    public String getCreateUserId() {
        return createUserId;
    } 

    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId; 
    } 

    public Long getMaterialConfigId() {
        return materialConfigId;
    } 

    public void setMaterialConfigId(Long materialConfigId) {
        this.materialConfigId = materialConfigId; 
    } 

    public Long getBid() {
        return bid;
    } 

    public void setBid(Long bid) {
        this.bid = bid; 
    } 

    public ZonedDateTime getBcreatedTime() {
        return bcreatedTime;
    } 

    public void setBcreatedTime(ZonedDateTime bcreatedTime) {
        this.bcreatedTime = bcreatedTime; 
    } 

    public String getMaterialName() {
        return materialName;
    } 

    public void setMaterialName(String materialName) {
        this.materialName = materialName; 
    } 

    public Long getCategory_id() {
        return category_id;
    } 

    public void setCategory_id(Long category_id) {
        this.category_id = category_id; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public String getPinyin() {
        return pinyin;
    } 

    public void setPinyin(String pinyin) {
        this.pinyin = pinyin; 
    } 

    public Long getCid() {
        return cid;
    } 

    public void setCid(Long cid) {
        this.cid = cid; 
    } 

    public ZonedDateTime getCcreatedTime() {
        return ccreatedTime;
    } 

    public void setCcreatedTime(ZonedDateTime ccreatedTime) {
        this.ccreatedTime = ccreatedTime; 
    } 

    public Long getMaterialId() {
        return materialId;
    } 

    public void setMaterialId(Long materialId) {
        this.materialId = materialId; 
    } 

    public Long getFrequency() {
        return frequency;
    } 

    public void setFrequency(Long frequency) {
        this.frequency = frequency; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public Long getTargetId() {
        return targetId;
    } 

    public void setTargetId(Long targetId) {
        this.targetId = targetId; 
    } 

    public BigDecimal getHighestScore() {
        return highestScore;
    } 

    public void setHighestScore(BigDecimal highestScore) {
        this.highestScore = highestScore; 
    } 

    public String getFilename() {
        return filename;
    } 

    public void setFilename(String filename) {
        this.filename = filename; 
    } 

    public String getScoreStatus() {
        return scoreStatus;
    } 

    public void setScoreStatus(String scoreStatus) {
        this.scoreStatus = scoreStatus; 
    } 

    public String getRecognizedText() {
        return recognizedText;
    } 

    public void setRecognizedText(String recognizedText) {
        this.recognizedText = recognizedText; 
    } 

    public Long getReadRecordId() {
        return readRecordId;
    } 

    public void setReadRecordId(Long readRecordId) {
        this.readRecordId = readRecordId; 
    } 

    public String getReread() {
        return reread;
    } 

    public void setReread(String reread) {
        this.reread = reread; 
    } 

}
