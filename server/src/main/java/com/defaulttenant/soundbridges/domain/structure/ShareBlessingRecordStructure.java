package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.entities.BlessingRecordsEntity; 
import com.defaulttenant.soundbridges.domain.entities.BlessingTemplateEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ShareBlessingRecordStructure {

    public String code;

    public String msg;

    public BlessingTemplateEntity dataBt;

    public BlessingRecordsEntity dataBr;

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public BlessingTemplateEntity getDataBt() {
        return dataBt;
    } 

    public void setDataBt(BlessingTemplateEntity dataBt) {
        this.dataBt = dataBt; 
    } 

    public BlessingRecordsEntity getDataBr() {
        return dataBr;
    } 

    public void setDataBr(BlessingRecordsEntity dataBr) {
        this.dataBr = dataBr; 
    } 

}
