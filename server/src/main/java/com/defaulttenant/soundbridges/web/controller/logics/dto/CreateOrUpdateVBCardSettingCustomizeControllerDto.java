package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsSettingEntity; 

public class CreateOrUpdateVBCardSettingCustomizeControllerDto {

    public VideoBusinessCardsSettingEntity settingParam;

    public VideoBusinessCardsSettingEntity getSettingParam() {
        return settingParam;
    } 

    public void setSettingParam(VideoBusinessCardsSettingEntity settingParam) {
        this.settingParam = settingParam; 
    } 

}
