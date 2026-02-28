package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class OrderCallbackRespStructure {

    @Label("消息类型 填写“OrderStatusNotifyResp”")
    public String msgType = "OrderStatusNotifyResp";

    @Label("该接口消息的版本号，本次所有的接口消息的版本都为“1.0”")
    public String msgVer = "1.0";

    @Label("返回码 0表示处理成功，1表示处理失败")
    public String returnCode = "0";

    @Label("returnCode取值为1时有效 返回错误信息")
    public String returnMsg;

    public String getMsgType() {
        return msgType;
    } 

    public void setMsgType(String msgType) {
        this.msgType = msgType; 
    } 

    public String getMsgVer() {
        return msgVer;
    } 

    public void setMsgVer(String msgVer) {
        this.msgVer = msgVer; 
    } 

    public String getReturnCode() {
        return returnCode;
    } 

    public void setReturnCode(String returnCode) {
        this.returnCode = returnCode; 
    } 

    public String getReturnMsg() {
        return returnMsg;
    } 

    public void setReturnMsg(String returnMsg) {
        this.returnMsg = returnMsg; 
    } 

}
