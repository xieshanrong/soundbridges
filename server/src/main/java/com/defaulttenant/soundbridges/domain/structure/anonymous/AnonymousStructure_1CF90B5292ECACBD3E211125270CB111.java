package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.RegistrationEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundRewardEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1CF90B5292ECACBD3E211125270CB111 {

    public RegistrationEntity registration;

    public SoundRewardEntity soundReward;

    public RegistrationEntity getRegistration() {
        return registration;
    } 

    public void setRegistration(RegistrationEntity registration) {
        this.registration = registration; 
    } 

    public SoundRewardEntity getSoundReward() {
        return soundReward;
    } 

    public void setSoundReward(SoundRewardEntity soundReward) {
        this.soundReward = soundReward; 
    } 

}
