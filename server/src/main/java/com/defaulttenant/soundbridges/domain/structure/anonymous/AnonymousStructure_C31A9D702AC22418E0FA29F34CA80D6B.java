package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C31A9D702AC22418E0FA29F34CA80D6B {

    public AnonymousStructure_A274036F51034D33F58D463A2F5815E2 aiPromptsConfig;

    public AnonymousStructure_A274036F51034D33F58D463A2F5815E2 getAiPromptsConfig() {
        return aiPromptsConfig;
    } 

    public void setAiPromptsConfig(AnonymousStructure_A274036F51034D33F58D463A2F5815E2 aiPromptsConfig) {
        this.aiPromptsConfig = aiPromptsConfig; 
    } 

}
