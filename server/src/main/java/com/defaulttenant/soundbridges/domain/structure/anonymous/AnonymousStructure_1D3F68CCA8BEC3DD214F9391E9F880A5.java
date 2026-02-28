package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_1D3F68CCA8BEC3DD214F9391E9F880A5 {

    public AnonymousStructure_D700819DA86A160D128E4042F9A4A049 functionIdConfig;

    public AnonymousStructure_D700819DA86A160D128E4042F9A4A049 getFunctionIdConfig() {
        return functionIdConfig;
    } 

    public void setFunctionIdConfig(AnonymousStructure_D700819DA86A160D128E4042F9A4A049 functionIdConfig) {
        this.functionIdConfig = functionIdConfig; 
    } 

}
