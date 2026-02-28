package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.BooleanEnumEnum; 

public class UserSettingCustomizeControllerDto {

    public BooleanEnumEnum autoPlaySound;

    public BooleanEnumEnum setFaceToFaceAsHome;

    public BooleanEnumEnum getAutoPlaySound() {
        return autoPlaySound;
    } 

    public void setAutoPlaySound(BooleanEnumEnum autoPlaySound) {
        this.autoPlaySound = autoPlaySound; 
    } 

    public BooleanEnumEnum getSetFaceToFaceAsHome() {
        return setFaceToFaceAsHome;
    } 

    public void setSetFaceToFaceAsHome(BooleanEnumEnum setFaceToFaceAsHome) {
        this.setFaceToFaceAsHome = setFaceToFaceAsHome; 
    } 

}
