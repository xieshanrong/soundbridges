package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.FeedBackEntity; 

public class CreateFeedBackCustomizeControllerDto {

    public FeedBackEntity feedBack;

    public FeedBackEntity getFeedBack() {
        return feedBack;
    } 

    public void setFeedBack(FeedBackEntity feedBack) {
        this.feedBack = feedBack; 
    } 

}
