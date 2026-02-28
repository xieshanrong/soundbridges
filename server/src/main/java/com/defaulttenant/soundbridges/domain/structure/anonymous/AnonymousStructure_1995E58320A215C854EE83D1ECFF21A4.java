package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1995E58320A215C854EE83D1ECFF21A4 {

    public AnonymousStructure_E1D8A838D868A0B6DF2A6658534B2280 lCAPUser;

    public AnonymousStructure_9D88C8159B58A7D36E7184D1CE3E73B1 userCancelRecord;

    public AnonymousStructure_E1D8A838D868A0B6DF2A6658534B2280 getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(AnonymousStructure_E1D8A838D868A0B6DF2A6658534B2280 lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

    public AnonymousStructure_9D88C8159B58A7D36E7184D1CE3E73B1 getUserCancelRecord() {
        return userCancelRecord;
    } 

    public void setUserCancelRecord(AnonymousStructure_9D88C8159B58A7D36E7184D1CE3E73B1 userCancelRecord) {
        this.userCancelRecord = userCancelRecord; 
    } 

}
