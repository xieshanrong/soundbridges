package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_024EC79C30039C72CB46A9DEA17B2254 {

    public String eventPrivacyPolicy;

    public String getEventPrivacyPolicy() {
        return eventPrivacyPolicy;
    } 

    public void setEventPrivacyPolicy(String eventPrivacyPolicy) {
        this.eventPrivacyPolicy = eventPrivacyPolicy; 
    } 

}
