package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FileBatchGetDownloadUrlRspDataStructure {

    public List<FileBatchGetDownloadUrlItemsStructure> items = new ArrayList<>();

    public List<FileBatchGetDownloadUrlItemsStructure> getItems() {
        return items;
    } 

    public void setItems(List<FileBatchGetDownloadUrlItemsStructure> items) {
        this.items = items; 
    } 

}
