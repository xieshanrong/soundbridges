package com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ChatMessageStructure {

    public String role;

    public Object content;

    public String getRole() {
        return role;
    } 

    public void setRole(String role) {
        this.role = role; 
    } 

    public Object getContent() {
        return content;
    } 

    public void setContent(Object content) {
        this.content = content; 
    } 

}
