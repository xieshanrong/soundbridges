package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.NewCallSubscriptionsEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_7255863007C8A9A37CF12371385685B6 {

    public NewCallSubscriptionsEntity newCallSubscriptions;

    public NewCallSubscriptionsEntity getNewCallSubscriptions() {
        return newCallSubscriptions;
    } 

    public void setNewCallSubscriptions(NewCallSubscriptionsEntity newCallSubscriptions) {
        this.newCallSubscriptions = newCallSubscriptions; 
    } 

}
