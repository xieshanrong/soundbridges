package com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CommonMarketBodyStructure {

    public SendMailNewStructure sendmail;

    public SendMailNewStructure getSendmail() {
        return sendmail;
    } 

    public void setSendmail(SendMailNewStructure sendmail) {
        this.sendmail = sendmail; 
    } 

}
