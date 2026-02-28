package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TextCheckRspDataStructure {

    public String msgId;

    public Long error_code;

    public TextCheckDataStructure data;

    public String getMsgId() {
        return msgId;
    } 

    public void setMsgId(String msgId) {
        this.msgId = msgId; 
    } 

    public Long getError_code() {
        return error_code;
    } 

    public void setError_code(Long error_code) {
        this.error_code = error_code; 
    } 

    public TextCheckDataStructure getData() {
        return data;
    } 

    public void setData(TextCheckDataStructure data) {
        this.data = data; 
    } 

}
