package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.FeedbackTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ReactionTypeEnum; 

public class ReviewInteractionsCustomizeControllerDto {

    public ReactionTypeEnum reaction;

    public String id;

    public FeedbackTypeEnum feedbackType;

    public String content;

    public ReactionTypeEnum getReaction() {
        return reaction;
    } 

    public void setReaction(ReactionTypeEnum reaction) {
        this.reaction = reaction; 
    } 

    public String getId() {
        return id;
    } 

    public void setId(String id) {
        this.id = id; 
    } 

    public FeedbackTypeEnum getFeedbackType() {
        return feedbackType;
    } 

    public void setFeedbackType(FeedbackTypeEnum feedbackType) {
        this.feedbackType = feedbackType; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

}
