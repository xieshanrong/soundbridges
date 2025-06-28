package com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 
import java.math.BigDecimal; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ChatCompletionsBodyStructure {

    public List<ChatMessageStructure> messages = new ArrayList<>();

    public BigDecimal temperature;

    public Long max_tokens;

    public List<ChatMessageStructure> getMessages() {
        return messages;
    } 

    public void setMessages(List<ChatMessageStructure> messages) {
        this.messages = messages; 
    } 

    public BigDecimal getTemperature() {
        return temperature;
    } 

    public void setTemperature(BigDecimal temperature) {
        this.temperature = temperature; 
    } 

    public Long getMax_tokens() {
        return max_tokens;
    } 

    public void setMax_tokens(Long max_tokens) {
        this.max_tokens = max_tokens; 
    } 

}
