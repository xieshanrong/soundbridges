package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class QuickContentVoStructure {

    public String quickContent;

    public String getQuickContent() {
        return quickContent;
    } 

    public void setQuickContent(String quickContent) {
        this.quickContent = quickContent; 
    } 

}
