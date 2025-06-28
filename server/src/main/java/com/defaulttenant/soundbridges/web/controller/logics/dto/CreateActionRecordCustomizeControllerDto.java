package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.structure.ActionRecordParamStructure; 

public class CreateActionRecordCustomizeControllerDto {

    public ActionRecordParamStructure Param;

    public ActionRecordParamStructure getParam() {
        return Param;
    } 

    public void setParam(ActionRecordParamStructure Param) {
        this.Param = Param; 
    } 

}
