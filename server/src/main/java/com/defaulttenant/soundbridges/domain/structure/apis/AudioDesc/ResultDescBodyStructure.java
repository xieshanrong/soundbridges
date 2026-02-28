package com.defaulttenant.soundbridges.domain.structure.apis.AudioDesc; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ResultDescBodyStructure {

    public Boolean stream;

    public List<AudioDesc_rep_messagesStructure> messages = new ArrayList<>();

    public String model;

    public Boolean getStream() {
        return stream;
    } 

    public void setStream(Boolean stream) {
        this.stream = stream; 
    } 

    public List<AudioDesc_rep_messagesStructure> getMessages() {
        return messages;
    } 

    public void setMessages(List<AudioDesc_rep_messagesStructure> messages) {
        this.messages = messages; 
    } 

    public String getModel() {
        return model;
    } 

    public void setModel(String model) {
        this.model = model; 
    } 

}
