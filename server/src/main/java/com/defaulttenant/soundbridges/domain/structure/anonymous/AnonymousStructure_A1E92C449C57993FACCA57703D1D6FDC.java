package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_A1E92C449C57993FACCA57703D1D6FDC {

    public AnonymousStructure_C88306F59E95EE62DB7496A15547BC00 whiteListManagement;

    public AnonymousStructure_C88306F59E95EE62DB7496A15547BC00 getWhiteListManagement() {
        return whiteListManagement;
    } 

    public void setWhiteListManagement(AnonymousStructure_C88306F59E95EE62DB7496A15547BC00 whiteListManagement) {
        this.whiteListManagement = whiteListManagement; 
    } 

}
