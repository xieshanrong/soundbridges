package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class OrderAcceptContractRootStructure {

    public ContractRootHeadStructure head;

    public ContractRootBodyStructure body;

    public ContractRootHeadStructure getHead() {
        return head;
    } 

    public void setHead(ContractRootHeadStructure head) {
        this.head = head; 
    } 

    public ContractRootBodyStructure getBody() {
        return body;
    } 

    public void setBody(ContractRootBodyStructure body) {
        this.body = body; 
    } 

}
