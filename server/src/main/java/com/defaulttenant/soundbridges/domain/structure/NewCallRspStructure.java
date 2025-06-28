package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.annotation.Label; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class NewCallRspStructure {

    @Label("消息模板ID")
    public String messageTemplateId;

    @Label("视频模板ID")
    public String videoTemplateId;

    @Label("类型")
    public String party;

    public String getMessageTemplateId() {
        return messageTemplateId;
    } 

    public void setMessageTemplateId(String messageTemplateId) {
        this.messageTemplateId = messageTemplateId; 
    } 

    public String getVideoTemplateId() {
        return videoTemplateId;
    } 

    public void setVideoTemplateId(String videoTemplateId) {
        this.videoTemplateId = videoTemplateId; 
    } 

    public String getParty() {
        return party;
    } 

    public void setParty(String party) {
        this.party = party; 
    } 

}
