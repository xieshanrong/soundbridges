package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class OrderCallbackRepStructure {

    @Label("消息类型 填写“OrderStatusNotifyReq”")
    public String msgType;

    @Label("该接口消息的版本号，本次所有的接口消息的版本都为“1.")
    public String msgVer;

    @Label("订单流水号")
    public String orderNo;

    @Label("订单状态")
    public String status;

    @Label("订单列表")
    public List<OrderListStructureStructure> orderList = new ArrayList<>();

    @Label("流水")
    public String channelNo;

    @Label("状态消息")
    public String statusMsg;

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

    public String getOrderNo() {
        return orderNo;
    } 

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo; 
    } 

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
    } 

    public List<OrderListStructureStructure> getOrderList() {
        return orderList;
    } 

    public void setOrderList(List<OrderListStructureStructure> orderList) {
        this.orderList = orderList; 
    } 

    public String getChannelNo() {
        return channelNo;
    } 

    public void setChannelNo(String channelNo) {
        this.channelNo = channelNo; 
    } 

    public String getStatusMsg() {
        return statusMsg;
    } 

    public void setStatusMsg(String statusMsg) {
        this.statusMsg = statusMsg; 
    } 

}
