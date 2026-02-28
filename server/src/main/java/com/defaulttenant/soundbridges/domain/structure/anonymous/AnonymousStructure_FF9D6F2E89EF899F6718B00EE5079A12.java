package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.SessionTypeEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.LocalDate; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_FF9D6F2E89EF899F6718B00EE5079A12 {

    public Long id;

    public String userId;

    public LocalDate faceToFaceSessionCreatedDate;

    public String chineseWeekDay;

    public ZonedDateTime sessionContentCreatedTime;

    public String content;

    public String operationType;

    public SessionTypeEnumEnum sessionType;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public LocalDate getFaceToFaceSessionCreatedDate() {
        return faceToFaceSessionCreatedDate;
    } 

    public void setFaceToFaceSessionCreatedDate(LocalDate faceToFaceSessionCreatedDate) {
        this.faceToFaceSessionCreatedDate = faceToFaceSessionCreatedDate; 
    } 

    public String getChineseWeekDay() {
        return chineseWeekDay;
    } 

    public void setChineseWeekDay(String chineseWeekDay) {
        this.chineseWeekDay = chineseWeekDay; 
    } 

    public ZonedDateTime getSessionContentCreatedTime() {
        return sessionContentCreatedTime;
    } 

    public void setSessionContentCreatedTime(ZonedDateTime sessionContentCreatedTime) {
        this.sessionContentCreatedTime = sessionContentCreatedTime; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public String getOperationType() {
        return operationType;
    } 

    public void setOperationType(String operationType) {
        this.operationType = operationType; 
    } 

    public SessionTypeEnumEnum getSessionType() {
        return sessionType;
    } 

    public void setSessionType(SessionTypeEnumEnum sessionType) {
        this.sessionType = sessionType; 
    } 

}
