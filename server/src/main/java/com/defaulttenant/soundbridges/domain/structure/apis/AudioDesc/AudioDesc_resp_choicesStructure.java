package com.defaulttenant.soundbridges.domain.structure.apis.AudioDesc; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AudioDesc_resp_choicesStructure {

    public Long index;

    public AudioDesc_resp_messageStructure message;

    public String finish_reason;

    public Long getIndex() {
        return index;
    } 

    public void setIndex(Long index) {
        this.index = index; 
    } 

    public AudioDesc_resp_messageStructure getMessage() {
        return message;
    } 

    public void setMessage(AudioDesc_resp_messageStructure message) {
        this.message = message; 
    } 

    public String getFinish_reason() {
        return finish_reason;
    } 

    public void setFinish_reason(String finish_reason) {
        this.finish_reason = finish_reason; 
    } 

}
