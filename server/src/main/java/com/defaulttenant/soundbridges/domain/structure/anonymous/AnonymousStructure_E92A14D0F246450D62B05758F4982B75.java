package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundRewardEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_E92A14D0F246450D62B05758F4982B75 {

    public SoundRewardEntity soundReward;

    public SoundRewardEntity getSoundReward() {
        return soundReward;
    } 

    public void setSoundReward(SoundRewardEntity soundReward) {
        this.soundReward = soundReward; 
    } 

}
