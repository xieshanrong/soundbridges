package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_257FED849F2308B2CC1303D0389F8F1B {

    public InviterRecordEntity inviterRecord;

    public InviteSoundRewardEntity inviteSoundReward;

    public InviterRecordEntity getInviterRecord() {
        return inviterRecord;
    } 

    public void setInviterRecord(InviterRecordEntity inviterRecord) {
        this.inviterRecord = inviterRecord; 
    } 

    public InviteSoundRewardEntity getInviteSoundReward() {
        return inviteSoundReward;
    } 

    public void setInviteSoundReward(InviteSoundRewardEntity inviteSoundReward) {
        this.inviteSoundReward = inviteSoundReward; 
    } 

}
