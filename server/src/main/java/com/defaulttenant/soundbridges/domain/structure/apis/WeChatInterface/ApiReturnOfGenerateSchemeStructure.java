package com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfGenerateSchemeStructure {

    public Long errcode;

    public String errmsg = "";

    public String openlink = "";

    public Long getErrcode() {
        return errcode;
    } 

    public void setErrcode(Long errcode) {
        this.errcode = errcode; 
    } 

    public String getErrmsg() {
        return errmsg;
    } 

    public void setErrmsg(String errmsg) {
        this.errmsg = errmsg; 
    } 

    public String getOpenlink() {
        return openlink;
    } 

    public void setOpenlink(String openlink) {
        this.openlink = openlink; 
    } 

}
