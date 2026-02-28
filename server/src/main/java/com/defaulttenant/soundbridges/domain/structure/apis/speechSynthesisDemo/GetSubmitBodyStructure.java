package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GetSubmitBodyStructure {

    public AsrRequestBodyConfigStructure config;

    public String file_url;

    public String job_id;

    public String status;

    public AsrRequestBodyConfigStructure getConfig() {
        return config;
    } 

    public void setConfig(AsrRequestBodyConfigStructure config) {
        this.config = config; 
    } 

    public String getFile_url() {
        return file_url;
    } 

    public void setFile_url(String file_url) {
        this.file_url = file_url; 
    } 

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

}
