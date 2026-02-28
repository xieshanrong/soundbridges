package com.defaulttenant.soundbridges.domain.structure.apis.AudioDesc; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AudioDesc_resp_messageStructure {

    public String role;

    public String content;

    public String getRole() {
        return role;
    } 

    public void setRole(String role) {
        this.role = role; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

}
