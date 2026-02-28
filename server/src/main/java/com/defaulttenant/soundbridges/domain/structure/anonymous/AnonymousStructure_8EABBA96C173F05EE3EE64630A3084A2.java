package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.AiPromptsConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2 {

    public AiPromptsConfigEntity aiPromptsConfig;

    public AiPromptsConfigEntity getAiPromptsConfig() {
        return aiPromptsConfig;
    } 

    public void setAiPromptsConfig(AiPromptsConfigEntity aiPromptsConfig) {
        this.aiPromptsConfig = aiPromptsConfig; 
    } 

}
