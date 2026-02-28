package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_3902280CB54C9A0D6AEB966B85E2B903 {

    public AnonymousStructure_08E655DBF3434AAAB88E2E4AED5CA76C soundUserSubtask;

    public AnonymousStructure_08E655DBF3434AAAB88E2E4AED5CA76C getSoundUserSubtask() {
        return soundUserSubtask;
    } 

    public void setSoundUserSubtask(AnonymousStructure_08E655DBF3434AAAB88E2E4AED5CA76C soundUserSubtask) {
        this.soundUserSubtask = soundUserSubtask; 
    } 

}
