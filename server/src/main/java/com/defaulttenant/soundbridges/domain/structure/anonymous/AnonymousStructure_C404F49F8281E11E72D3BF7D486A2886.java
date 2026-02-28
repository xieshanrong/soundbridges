package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C404F49F8281E11E72D3BF7D486A2886 {

    public Long id;

    public ZonedDateTime createdTime;

    public ZonedDateTime updatedTime;

    public String title;

    public String subtitle;

    public String timeText;

    public ZonedDateTime endTime;

    public ZonedDateTime startTime;

    public String promptRichText;

    public String endTimeText;

    public String url;

    public ZonedDateTime registrationEndTime;

    public ZonedDateTime registrationStartTime;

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

    public String getTitle() {
        return title;
    } 

    public void setTitle(String title) {
        this.title = title; 
    } 

    public String getSubtitle() {
        return subtitle;
    } 

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle; 
    } 

    public String getTimeText() {
        return timeText;
    } 

    public void setTimeText(String timeText) {
        this.timeText = timeText; 
    } 

    public ZonedDateTime getEndTime() {
        return endTime;
    } 

    public void setEndTime(ZonedDateTime endTime) {
        this.endTime = endTime; 
    } 

    public ZonedDateTime getStartTime() {
        return startTime;
    } 

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime; 
    } 

    public String getPromptRichText() {
        return promptRichText;
    } 

    public void setPromptRichText(String promptRichText) {
        this.promptRichText = promptRichText; 
    } 

    public String getEndTimeText() {
        return endTimeText;
    } 

    public void setEndTimeText(String endTimeText) {
        this.endTimeText = endTimeText; 
    } 

    public String getUrl() {
        return url;
    } 

    public void setUrl(String url) {
        this.url = url; 
    } 

    public ZonedDateTime getRegistrationEndTime() {
        return registrationEndTime;
    } 

    public void setRegistrationEndTime(ZonedDateTime registrationEndTime) {
        this.registrationEndTime = registrationEndTime; 
    } 

    public ZonedDateTime getRegistrationStartTime() {
        return registrationStartTime;
    } 

    public void setRegistrationStartTime(ZonedDateTime registrationStartTime) {
        this.registrationStartTime = registrationStartTime; 
    } 

}
