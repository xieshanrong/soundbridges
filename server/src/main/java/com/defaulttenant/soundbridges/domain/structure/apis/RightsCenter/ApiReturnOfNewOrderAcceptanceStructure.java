package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfNewOrderAcceptanceStructure {

    public String ResultCode = "";

    public String ResultMsg = "";

    public String getResultCode() {
        return ResultCode;
    } 

    public void setResultCode(String ResultCode) {
        this.ResultCode = ResultCode; 
    } 

    public String getResultMsg() {
        return ResultMsg;
    } 

    public void setResultMsg(String ResultMsg) {
        this.ResultMsg = ResultMsg; 
    } 

}
