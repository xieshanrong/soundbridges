package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.defaulttenant.soundbridges.annotation.Label; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class NewCallReqStructure {

    @Label("手机号")
    public String phone;

    @Label("唯一标识")
    public String callIdentifier;

    @Label("类型")
    public String party;

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public String getCallIdentifier() {
        return callIdentifier;
    } 

    public void setCallIdentifier(String callIdentifier) {
        this.callIdentifier = callIdentifier; 
    } 

    public String getParty() {
        return party;
    } 

    public void setParty(String party) {
        this.party = party; 
    } 

}
