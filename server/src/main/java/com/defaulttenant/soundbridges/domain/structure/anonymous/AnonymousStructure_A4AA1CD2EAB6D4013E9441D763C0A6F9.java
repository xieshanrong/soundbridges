package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesActionRecordsEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9 {

    public SoundBridgesActionRecordsEntity soundBridgesActionRecords;

    public LCAPUser lCAPUser;

    public SoundBridgesActionRecordsEntity getSoundBridgesActionRecords() {
        return soundBridgesActionRecords;
    } 

    public void setSoundBridgesActionRecords(SoundBridgesActionRecordsEntity soundBridgesActionRecords) {
        this.soundBridgesActionRecords = soundBridgesActionRecords; 
    } 

    public LCAPUser getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(LCAPUser lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

}
