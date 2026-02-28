package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_30D60C159503FD28AB8DA7D39A0958D9 {

    public InviteSoundRewardEntity inviteSoundReward;

    public InviteSoundRewardEntity getInviteSoundReward() {
        return inviteSoundReward;
    } 

    public void setInviteSoundReward(InviteSoundRewardEntity inviteSoundReward) {
        this.inviteSoundReward = inviteSoundReward; 
    } 

}
