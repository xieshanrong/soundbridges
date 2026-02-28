package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.structure.VideoBusinessCardsSettingDataStructure; 

public class CreateOrUpdateVideoBusinessCardsSettingCustomizeControllerDto {

    public VideoBusinessCardsSettingDataStructure VideoBusinessCardsSettingData;

    public VideoBusinessCardsSettingDataStructure getVideoBusinessCardsSettingData() {
        return VideoBusinessCardsSettingData;
    } 

    public void setVideoBusinessCardsSettingData(VideoBusinessCardsSettingDataStructure VideoBusinessCardsSettingData) {
        this.VideoBusinessCardsSettingData = VideoBusinessCardsSettingData; 
    } 

}
