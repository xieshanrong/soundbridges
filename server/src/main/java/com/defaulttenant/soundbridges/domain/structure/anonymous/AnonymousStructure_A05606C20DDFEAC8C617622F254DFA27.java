package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A05606C20DDFEAC8C617622F254DFA27 {

    public LCAPRole lCAPRole;

    public AnonymousStructure_13D3F49139E508AF39DA8E445DF0D8F9 lCAPUser;

    public AnonymousStructure_3FB8386C5C8333CFDD7D3E9536067A40 lCAPUserRoleMapping;

    public LCAPRole getLCAPRole() {
        return lCAPRole;
    } 

    public void setLCAPRole(LCAPRole lCAPRole) {
        this.lCAPRole = lCAPRole; 
    } 

    public AnonymousStructure_13D3F49139E508AF39DA8E445DF0D8F9 getLCAPUser() {
        return lCAPUser;
    } 

    public void setLCAPUser(AnonymousStructure_13D3F49139E508AF39DA8E445DF0D8F9 lCAPUser) {
        this.lCAPUser = lCAPUser; 
    } 

    public AnonymousStructure_3FB8386C5C8333CFDD7D3E9536067A40 getLCAPUserRoleMapping() {
        return lCAPUserRoleMapping;
    } 

    public void setLCAPUserRoleMapping(AnonymousStructure_3FB8386C5C8333CFDD7D3E9536067A40 lCAPUserRoleMapping) {
        this.lCAPUserRoleMapping = lCAPUserRoleMapping; 
    } 

}
