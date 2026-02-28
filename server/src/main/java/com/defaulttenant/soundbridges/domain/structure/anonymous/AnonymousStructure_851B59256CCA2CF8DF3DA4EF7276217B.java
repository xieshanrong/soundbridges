package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.InvitationCodeRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_851B59256CCA2CF8DF3DA4EF7276217B {

    public InvitationCodeRecordEntity invitationCodeRecord;

    public InvitationCodeRecordEntity getInvitationCodeRecord() {
        return invitationCodeRecord;
    } 

    public void setInvitationCodeRecord(InvitationCodeRecordEntity invitationCodeRecord) {
        this.invitationCodeRecord = invitationCodeRecord; 
    } 

}
