package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AsrCallBackParamStructure {

    public String job_id;

    public String status;

    public String text;

    public String getJob_id() {
        return job_id;
    } 

    public void setJob_id(String job_id) {
        this.job_id = job_id; 
    } 

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
    } 

    public String getText() {
        return text;
    } 

    public void setText(String text) {
        this.text = text; 
    } 

}
