package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F25685D31B49F0A153094FAFEBDB92EF {

    public InviterRecordEntity inviterRecord;

    public AnonymousStructure_463BDA2D2FFCBDF771DC1AEA5C772AEE lCAPUser;

    public InviteSoundRewardEntity inviteSoundReward;

    public InviterRecordEntity getInviterRecord() {
        return inviterRecord;
    } 

    public void setInviterRecord(InviterRecordEntity inviterRecord) {
        this.inviterRecord = inviterRecord; 
    } 

    public AnonymousStructure_463BDA2D2FFCBDF771DC1AEA5C772AEE getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(AnonymousStructure_463BDA2D2FFCBDF771DC1AEA5C772AEE lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

    public InviteSoundRewardEntity getInviteSoundReward() {
        return inviteSoundReward;
    } 

    public void setInviteSoundReward(InviteSoundRewardEntity inviteSoundReward) {
        this.inviteSoundReward = inviteSoundReward; 
    } 

}
