package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C22C904A8FAD5510B2E71E3D009F89D8 {

    public AnonymousStructure_178BC52E336BB043632C8EBDDA1C6710 soundUserSubtask;

    public AnonymousStructure_178BC52E336BB043632C8EBDDA1C6710 getSoundUserSubtask() {
        return soundUserSubtask;
    } 

    public void setSoundUserSubtask(AnonymousStructure_178BC52E336BB043632C8EBDDA1C6710 soundUserSubtask) {
        this.soundUserSubtask = soundUserSubtask; 
    } 

}
