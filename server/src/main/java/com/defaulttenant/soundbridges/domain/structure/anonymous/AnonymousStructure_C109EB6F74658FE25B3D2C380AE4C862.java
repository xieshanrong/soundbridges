package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SoundNotificationPersonnelListEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862 {

    public SoundNotificationPersonnelListEntity soundNotificationPersonnelList;

    public SoundNotificationPersonnelListEntity getSoundNotificationPersonnelList() {
        return soundNotificationPersonnelList;
    } 

    public void setSoundNotificationPersonnelList(SoundNotificationPersonnelListEntity soundNotificationPersonnelList) {
        this.soundNotificationPersonnelList = soundNotificationPersonnelList; 
    } 

}
