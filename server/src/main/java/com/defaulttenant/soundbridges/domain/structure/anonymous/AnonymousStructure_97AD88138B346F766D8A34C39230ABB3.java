package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_97AD88138B346F766D8A34C39230ABB3 {

    public AnonymousStructure_44022A9C98AA8E20738A63BD49FD4A01 invitationCodeRecord;

    public AnonymousStructure_44022A9C98AA8E20738A63BD49FD4A01 getInvitationCodeRecord() {
        return invitationCodeRecord;
    } 

    public void setInvitationCodeRecord(AnonymousStructure_44022A9C98AA8E20738A63BD49FD4A01 invitationCodeRecord) {
        this.invitationCodeRecord = invitationCodeRecord; 
    } 

}
