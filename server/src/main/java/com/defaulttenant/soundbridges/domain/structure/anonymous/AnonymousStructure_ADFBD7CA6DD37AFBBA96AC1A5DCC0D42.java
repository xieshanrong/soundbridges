package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.CatalogRecordsEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_ADFBD7CA6DD37AFBBA96AC1A5DCC0D42 {

    public CatalogRecordsEntity catalogRecords;

    public CatalogRecordsEntity getCatalogRecords() {
        return catalogRecords;
    } 

    public void setCatalogRecords(CatalogRecordsEntity catalogRecords) {
        this.catalogRecords = catalogRecords; 
    } 

}
