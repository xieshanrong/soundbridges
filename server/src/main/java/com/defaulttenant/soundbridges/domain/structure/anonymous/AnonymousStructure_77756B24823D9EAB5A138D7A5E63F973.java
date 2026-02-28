package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_77756B24823D9EAB5A138D7A5E63F973 {

    public AnonymousStructure_056709302233ADF1FBF2B17F05F18A91 lCAPUser;

    public AnonymousStructure_3238B1FFF5D93F0D177B1F1740958F07 registration;

    public AnonymousStructure_71A8EDBD763F650968D0E9169418110F inviteSoundReward;

    public AnonymousStructure_056709302233ADF1FBF2B17F05F18A91 getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(AnonymousStructure_056709302233ADF1FBF2B17F05F18A91 lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

    public AnonymousStructure_3238B1FFF5D93F0D177B1F1740958F07 getRegistration() {
        return registration;
    } 

    public void setRegistration(AnonymousStructure_3238B1FFF5D93F0D177B1F1740958F07 registration) {
        this.registration = registration; 
    } 

    public AnonymousStructure_71A8EDBD763F650968D0E9169418110F getInviteSoundReward() {
        return inviteSoundReward;
    } 

    public void setInviteSoundReward(AnonymousStructure_71A8EDBD763F650968D0E9169418110F inviteSoundReward) {
        this.inviteSoundReward = inviteSoundReward; 
    } 

}
