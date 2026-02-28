package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.CollectionProgressEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE {

    public CollectionProgressEntity collectionProgress;

    public CollectionProgressEntity getCollectionProgress() {
        return collectionProgress;
    } 

    public void setCollectionProgress(CollectionProgressEntity collectionProgress) {
        this.collectionProgress = collectionProgress; 
    } 

}
