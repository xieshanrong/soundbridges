package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_55EC0DD15733B10FBBC540DC36B44C21 {

    public InviterRecordEntity inviterRecord;

    public InviteSoundRewardEntity inviteSoundReward;

    public LCAPUser lCAPUser;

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

    public LCAPUser getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(LCAPUser lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

}
