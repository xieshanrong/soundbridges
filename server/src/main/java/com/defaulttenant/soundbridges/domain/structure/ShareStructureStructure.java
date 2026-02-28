package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ShareStructureStructure {

    @Label("类型")
    public String type;

    @Label("数据")
    public String data;

    @Label("信息类型")
    public String msgtype;

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
    } 

    public String getData() {
        return data;
    } 

    public void setData(String data) {
        this.data = data; 
    } 

    public String getMsgtype() {
        return msgtype;
    } 

    public void setMsgtype(String msgtype) {
        this.msgtype = msgtype; 
    } 

}
