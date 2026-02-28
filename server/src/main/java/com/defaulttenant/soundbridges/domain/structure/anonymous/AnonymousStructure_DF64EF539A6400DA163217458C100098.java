package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.UserSettingEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_DF64EF539A6400DA163217458C100098 {

    public UserSettingEntity userSetting;

    public UserSettingEntity getUserSetting() {
        return userSetting;
    } 

    public void setUserSetting(UserSettingEntity userSetting) {
        this.userSetting = userSetting; 
    } 

}
