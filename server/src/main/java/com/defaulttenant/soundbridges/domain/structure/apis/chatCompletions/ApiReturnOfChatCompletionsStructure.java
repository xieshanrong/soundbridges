package com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfChatCompletionsStructure {

    public String id = "";

    public String object = "";

    public String created = "";

    public String model = "";

    public List<ChatChoicesStructure> choices = new ArrayList<>();

    public ChatUsageStructure usage;

    public String getId() {
        return id;
    } 

    public void setId(String id) {
        this.id = id; 
    } 

    public String getObject() {
        return object;
    } 

    public void setObject(String object) {
        this.object = object; 
    } 

    public String getCreated() {
        return created;
    } 

    public void setCreated(String created) {
        this.created = created; 
    } 

    public String getModel() {
        return model;
    } 

    public void setModel(String model) {
        this.model = model; 
    } 

    public List<ChatChoicesStructure> getChoices() {
        return choices;
    } 

    public void setChoices(List<ChatChoicesStructure> choices) {
        this.choices = choices; 
    } 

    public ChatUsageStructure getUsage() {
        return usage;
    } 

    public void setUsage(ChatUsageStructure usage) {
        this.usage = usage; 
    } 

}
