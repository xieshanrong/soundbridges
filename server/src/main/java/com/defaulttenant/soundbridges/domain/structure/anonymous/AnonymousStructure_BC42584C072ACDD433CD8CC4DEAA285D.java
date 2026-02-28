package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.annotation.UnionTypes; 
import com.defaulttenant.soundbridges.config.UnionTypeParseDeserializer; 
import com.defaulttenant.soundbridges.domain.enumeration.ContentTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.FeedbackTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_BC42584C072ACDD433CD8CC4DEAA285D {

    public Long id;

    public String content;

    public ContentTypeEnumEnum type;

    public String mediaUrl;

    public Boolean isUser;

    public String duration;

    public String size;

    public String userId;

    public Boolean isGuiding;

    public String guide;

    public String answer;

    public String img;

    public String commentText;

    public FeedbackTypeEnum feedbackType;

    @UnionTypes("[{\"type\":\"java.lang.String\"},{\"type\":\"java.lang.Long\"}]")
    @JsonDeserialize(using = UnionTypeParseDeserializer.class)
    public Object hasCommented;

    @UnionTypes("[{\"type\":\"java.lang.Long\"},{\"type\":\"com.defaulttenant.soundbridges.domain.enumeration.ReactionTypeEnum\"}]")
    @JsonDeserialize(using = UnionTypeParseDeserializer.class)
    public Object reaction;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public ContentTypeEnumEnum getType() {
        return type;
    } 

    public void setType(ContentTypeEnumEnum type) {
        this.type = type; 
    } 

    public String getMediaUrl() {
        return mediaUrl;
    } 

    public void setMediaUrl(String mediaUrl) {
        this.mediaUrl = mediaUrl; 
    } 

    public Boolean getIsUser() {
        return isUser;
    } 

    public void setIsUser(Boolean isUser) {
        this.isUser = isUser; 
    } 

    public String getDuration() {
        return duration;
    } 

    public void setDuration(String duration) {
        this.duration = duration; 
    } 

    public String getSize() {
        return size;
    } 

    public void setSize(String size) {
        this.size = size; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public Boolean getIsGuiding() {
        return isGuiding;
    } 

    public void setIsGuiding(Boolean isGuiding) {
        this.isGuiding = isGuiding; 
    } 

    public String getGuide() {
        return guide;
    } 

    public void setGuide(String guide) {
        this.guide = guide; 
    } 

    public String getAnswer() {
        return answer;
    } 

    public void setAnswer(String answer) {
        this.answer = answer; 
    } 

    public String getImg() {
        return img;
    } 

    public void setImg(String img) {
        this.img = img; 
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

    public Object getHasCommented() {
        return hasCommented;
    } 

    public void setHasCommented(Object hasCommented) {
        this.hasCommented = hasCommented; 
    } 

    public Object getReaction() {
        return reaction;
    } 

    public void setReaction(Object reaction) {
        this.reaction = reaction; 
    } 

}
