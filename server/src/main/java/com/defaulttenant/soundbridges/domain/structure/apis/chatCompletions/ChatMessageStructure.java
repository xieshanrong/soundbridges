package com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions; 

import com.defaulttenant.soundbridges.annotation.UnionTypes; 
import com.defaulttenant.soundbridges.config.UnionTypeParseDeserializer; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ChatMessageStructure {

    public String role;

    @UnionTypes("[{\"type\":\"java.lang.String\"},{\"type\":\"java.util.List\",\"valueArguments\":[{\"type\":\"com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ContentStructure\"}]}]")
    @JsonDeserialize(using = UnionTypeParseDeserializer.class)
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
