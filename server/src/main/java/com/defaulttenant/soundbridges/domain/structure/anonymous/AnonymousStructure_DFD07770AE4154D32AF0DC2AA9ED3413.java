package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.domain.entities.NewCallSubscriptionsEntity; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_DFD07770AE4154D32AF0DC2AA9ED3413 {

    public NewCallSubscriptionsEntity newCallSubscriptions;

    public NewCallSubscriptionsEntity getNewCallSubscriptions() {
        return newCallSubscriptions;
    } 

    public void setNewCallSubscriptions(NewCallSubscriptionsEntity newCallSubscriptions) {
        this.newCallSubscriptions = newCallSubscriptions; 
    } 

}
