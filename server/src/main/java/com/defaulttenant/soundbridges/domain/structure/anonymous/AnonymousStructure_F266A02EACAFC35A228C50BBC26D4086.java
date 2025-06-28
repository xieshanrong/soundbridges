package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.AiPromptsConfigEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F266A02EACAFC35A228C50BBC26D4086 {

    public AiPromptsConfigEntity aiPromptsConfig;

    public AiPromptsConfigEntity getAiPromptsConfig() {
        return aiPromptsConfig;
    } 

    public void setAiPromptsConfig(AiPromptsConfigEntity aiPromptsConfig) {
        this.aiPromptsConfig = aiPromptsConfig; 
    } 

}
