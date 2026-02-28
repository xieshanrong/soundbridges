package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.InviteSoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.entities.RegistrationEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_67835270F457EE7C5D91A9E0E05035B7 {

    public InviteSoundRewardEntity inviteSoundReward;

    public RegistrationEntity registration;

    public InviteSoundRewardEntity getInviteSoundReward() {
        return inviteSoundReward;
    } 

    public void setInviteSoundReward(InviteSoundRewardEntity inviteSoundReward) {
        this.inviteSoundReward = inviteSoundReward; 
    } 

    public RegistrationEntity getRegistration() {
        return registration;
    } 

    public void setRegistration(RegistrationEntity registration) {
        this.registration = registration; 
    } 

}
