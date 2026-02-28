package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.FeedBackEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_91DDAE98405A8AC0139A689F9958421E {

    public FeedBackEntity feedBack;

    public FeedBackEntity getFeedBack() {
        return feedBack;
    } 

    public void setFeedBack(FeedBackEntity feedBack) {
        this.feedBack = feedBack; 
    } 

}
