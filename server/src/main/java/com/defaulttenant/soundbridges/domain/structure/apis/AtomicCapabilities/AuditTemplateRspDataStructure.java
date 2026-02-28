package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AuditTemplateRspDataStructure {

    public String code;

    public String msg;

    public List<AuditTemplateDataStructure> data = new ArrayList<>();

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

    public List<AuditTemplateDataStructure> getData() {
        return data;
    } 

    public void setData(List<AuditTemplateDataStructure> data) {
        this.data = data; 
    } 

}
