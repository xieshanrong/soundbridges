package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.FeedbackTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ReactionTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ReviewInteractionsEntity {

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

    @Label("回复内容id")
    public Long reviewId;

    @Label("用户id")
    public String userId;

    @Label("互动类型")
    public ReactionTypeEnum reaction = ReactionTypeEnum.FIELD_3;

    @Label("是否已评论,0-已评论，1-未评论")
    public String hasCommented = "1";

    @Label("评论内容")
    public String commentText;

    @Label("反馈类型")
    public FeedbackTypeEnum feedbackType;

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

    public Long getReviewId() {
        return reviewId;
    } 

    public void setReviewId(Long reviewId) {
        this.reviewId = reviewId; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public ReactionTypeEnum getReaction() {
        return reaction;
    } 

    public void setReaction(ReactionTypeEnum reaction) {
        this.reaction = reaction; 
    } 

    public String getHasCommented() {
        return hasCommented;
    } 

    public void setHasCommented(String hasCommented) {
        this.hasCommented = hasCommented; 
    } 

    public String getCommentText() {
        return commentText;
    } 

    public void setCommentText(String commentText) {
        this.commentText = commentText; 
    } 

    public FeedbackTypeEnum getFeedbackType() {
        return feedbackType;
    } 

    public void setFeedbackType(FeedbackTypeEnum feedbackType) {
        this.feedbackType = feedbackType; 
    } 

}
