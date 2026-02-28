package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5917950B63CF550B97A772B20BC20041 {

    public AnonymousStructure_A2C41419D709DA09ADFFC3AF3413A041 smsTemplate;

    public AnonymousStructure_A2C41419D709DA09ADFFC3AF3413A041 getSmsTemplate() {
        return smsTemplate;
    } 

    public void setSmsTemplate(AnonymousStructure_A2C41419D709DA09ADFFC3AF3413A041 smsTemplate) {
        this.smsTemplate = smsTemplate; 
    } 

}
