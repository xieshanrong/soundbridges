package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfOrderAcceptStructure {

    public ContractRootRspStructure contractRoot;

    public ContractRootRspStructure getContractRoot() {
        return contractRoot;
    } 

    public void setContractRoot(ContractRootRspStructure contractRoot) {
        this.contractRoot = contractRoot; 
    } 

}
