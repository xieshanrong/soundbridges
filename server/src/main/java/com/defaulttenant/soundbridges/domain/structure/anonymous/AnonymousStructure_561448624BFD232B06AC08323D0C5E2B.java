package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.FunctionIdConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.WhiteListManagementEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_561448624BFD232B06AC08323D0C5E2B {

    public WhiteListManagementEntity whiteListManagement;

    public FunctionIdConfigEntity functionIdConfig;

    public WhiteListManagementEntity getWhiteListManagement() {
        return whiteListManagement;
    } 

    public void setWhiteListManagement(WhiteListManagementEntity whiteListManagement) {
        this.whiteListManagement = whiteListManagement; 
    } 

    public FunctionIdConfigEntity getFunctionIdConfig() {
        return functionIdConfig;
    } 

    public void setFunctionIdConfig(FunctionIdConfigEntity functionIdConfig) {
        this.functionIdConfig = functionIdConfig; 
    } 

}
