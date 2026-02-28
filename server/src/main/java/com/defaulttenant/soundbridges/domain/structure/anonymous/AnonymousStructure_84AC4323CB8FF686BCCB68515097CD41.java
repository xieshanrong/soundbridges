package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.ReviewInteractionsEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_84AC4323CB8FF686BCCB68515097CD41 {

    public ReviewInteractionsEntity reviewInteractions;

    public ReviewInteractionsEntity getReviewInteractions() {
        return reviewInteractions;
    } 

    public void setReviewInteractions(ReviewInteractionsEntity reviewInteractions) {
        this.reviewInteractions = reviewInteractions; 
    } 

}
