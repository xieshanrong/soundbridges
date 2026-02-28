package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_DF735ACFE8797BE9BAA6E4CA999099D8 {

    public Long receivedTotalAmount;

    public Long pendingCount;

    public Long getReceivedTotalAmount() {
        return receivedTotalAmount;
    } 

    public void setReceivedTotalAmount(Long receivedTotalAmount) {
        this.receivedTotalAmount = receivedTotalAmount; 
    } 

    public Long getPendingCount() {
        return pendingCount;
    } 

    public void setPendingCount(Long pendingCount) {
        this.pendingCount = pendingCount; 
    } 

}
