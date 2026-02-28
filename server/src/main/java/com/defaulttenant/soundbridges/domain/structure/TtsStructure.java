package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TtsStructure {

    public String gender;

    public Long speed;

    public Long pitch;

    public String getGender() {
        return gender;
    } 

    public void setGender(String gender) {
        this.gender = gender; 
    } 

    public Long getSpeed() {
        return speed;
    } 

    public void setSpeed(Long speed) {
        this.speed = speed; 
    } 

    public Long getPitch() {
        return pitch;
    } 

    public void setPitch(Long pitch) {
        this.pitch = pitch; 
    } 

}
