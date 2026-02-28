package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.FunctionIdConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1392EE34756A65CE34E6937EC6676E39 {

    public FunctionIdConfigEntity functionIdConfig;

    public FunctionIdConfigEntity getFunctionIdConfig() {
        return functionIdConfig;
    } 

    public void setFunctionIdConfig(FunctionIdConfigEntity functionIdConfig) {
        this.functionIdConfig = functionIdConfig; 
    } 

}
