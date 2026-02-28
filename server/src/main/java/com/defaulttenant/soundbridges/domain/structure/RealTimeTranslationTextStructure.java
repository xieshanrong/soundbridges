package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class RealTimeTranslationTextStructure {

    @Label("文本内容")
    public String sourceInfo;

    public String srcIfDelPct;

    public String targetInfo;

    public String seqNo;

    public String trgIfDelPct;

    public String msgtype;

    public String getSourceInfo() {
        return sourceInfo;
    } 

    public void setSourceInfo(String sourceInfo) {
        this.sourceInfo = sourceInfo; 
    } 

    public String getSrcIfDelPct() {
        return srcIfDelPct;
    } 

    public void setSrcIfDelPct(String srcIfDelPct) {
        this.srcIfDelPct = srcIfDelPct; 
    } 

    public String getTargetInfo() {
        return targetInfo;
    } 

    public void setTargetInfo(String targetInfo) {
        this.targetInfo = targetInfo; 
    } 

    public String getSeqNo() {
        return seqNo;
    } 

    public void setSeqNo(String seqNo) {
        this.seqNo = seqNo; 
    } 

    public String getTrgIfDelPct() {
        return trgIfDelPct;
    } 

    public void setTrgIfDelPct(String trgIfDelPct) {
        this.trgIfDelPct = trgIfDelPct; 
    } 

    public String getMsgtype() {
        return msgtype;
    } 

    public void setMsgtype(String msgtype) {
        this.msgtype = msgtype; 
    } 

}
