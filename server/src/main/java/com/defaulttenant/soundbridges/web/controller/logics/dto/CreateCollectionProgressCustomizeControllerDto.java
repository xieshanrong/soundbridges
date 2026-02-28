package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.CollectionProgressStatusEnum; 

public class CreateCollectionProgressCustomizeControllerDto {

    public CollectionProgressStatusEnum CollectionProgressStatus;

    public CollectionProgressStatusEnum getCollectionProgressStatus() {
        return CollectionProgressStatus;
    } 

    public void setCollectionProgressStatus(CollectionProgressStatusEnum CollectionProgressStatus) {
        this.CollectionProgressStatus = CollectionProgressStatus; 
    } 

}
