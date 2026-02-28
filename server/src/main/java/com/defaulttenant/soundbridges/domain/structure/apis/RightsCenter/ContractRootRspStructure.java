package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ContractRootRspStructure {

    public ContractRootRspHeadStructure head;

    public ContractRootRspBodyStructure body;

    public ContractRootRspHeadStructure getHead() {
        return head;
    } 

    public void setHead(ContractRootRspHeadStructure head) {
        this.head = head; 
    } 

    public ContractRootRspBodyStructure getBody() {
        return body;
    } 

    public void setBody(ContractRootRspBodyStructure body) {
        this.body = body; 
    } 

}
