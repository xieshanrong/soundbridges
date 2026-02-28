package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundRewardEntity; 
import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_9B3C045892B374DAEB91CC77201B55BD {

    public SoundRewardEntity soundReward;

    public UserEnrollmentEntity userEnrollment;

    public SoundRewardEntity getSoundReward() {
        return soundReward;
    } 

    public void setSoundReward(SoundRewardEntity soundReward) {
        this.soundReward = soundReward; 
    } 

    public UserEnrollmentEntity getUserEnrollment() {
        return userEnrollment;
    } 

    public void setUserEnrollment(UserEnrollmentEntity userEnrollment) {
        this.userEnrollment = userEnrollment; 
    } 

}
