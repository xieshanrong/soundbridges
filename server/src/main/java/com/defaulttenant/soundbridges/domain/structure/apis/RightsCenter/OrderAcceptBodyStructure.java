package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class OrderAcceptBodyStructure {

    public OrderAcceptContractRootStructure contractRoot;

    public OrderAcceptContractRootStructure getContractRoot() {
        return contractRoot;
    } 

    public void setContractRoot(OrderAcceptContractRootStructure contractRoot) {
        this.contractRoot = contractRoot; 
    } 

}
