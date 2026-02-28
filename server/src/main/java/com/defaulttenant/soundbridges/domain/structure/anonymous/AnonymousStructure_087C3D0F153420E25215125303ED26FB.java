package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SmsTemplateEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_087C3D0F153420E25215125303ED26FB {

    public SmsTemplateEntity smsTemplate;

    public SmsTemplateEntity getSmsTemplate() {
        return smsTemplate;
    } 

    public void setSmsTemplate(SmsTemplateEntity smsTemplate) {
        this.smsTemplate = smsTemplate; 
    } 

}
