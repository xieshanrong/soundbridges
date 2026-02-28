package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.domain.enumeration.TokenStatusEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class LoginTokenResultStructure {

    @Label("错误码")
    public String resultCode;

    @Label("错误信息")
    public String resultMsg;

    @Label("token状态")
    public TokenStatusEnum tokenStatus = TokenStatusEnum.FIELD_1;

    public String getResultCode() {
        return resultCode;
    } 

    public void setResultCode(String resultCode) {
        this.resultCode = resultCode; 
    } 

    public String getResultMsg() {
        return resultMsg;
    } 

    public void setResultMsg(String resultMsg) {
        this.resultMsg = resultMsg; 
    } 

    public TokenStatusEnum getTokenStatus() {
        return tokenStatus;
    } 

    public void setTokenStatus(TokenStatusEnum tokenStatus) {
        this.tokenStatus = tokenStatus; 
    } 

}
