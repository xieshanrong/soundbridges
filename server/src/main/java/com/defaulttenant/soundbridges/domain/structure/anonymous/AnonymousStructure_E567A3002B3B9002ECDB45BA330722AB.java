package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_E567A3002B3B9002ECDB45BA330722AB {

    public AnonymousStructure_9A9F00CFE542C32E2FD7055EC752D98F materialRecordFrequency;

    public AnonymousStructure_9A9F00CFE542C32E2FD7055EC752D98F getMaterialRecordFrequency() {
        return materialRecordFrequency;
    } 

    public void setMaterialRecordFrequency(AnonymousStructure_9A9F00CFE542C32E2FD7055EC752D98F materialRecordFrequency) {
        this.materialRecordFrequency = materialRecordFrequency; 
    } 

}
