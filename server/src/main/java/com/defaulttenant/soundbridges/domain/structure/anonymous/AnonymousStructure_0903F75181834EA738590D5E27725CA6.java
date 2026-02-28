package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.VoiceEvaluationDetailedEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0903F75181834EA738590D5E27725CA6 {

    public VoiceEvaluationDetailedEntity voiceEvaluationDetailed;

    public AnonymousStructure_A37B213785A01E3A346293203F02CB01 fileUploadRecord;

    public VoiceEvaluationDetailedEntity getVoiceEvaluationDetailed() {
        return voiceEvaluationDetailed;
    } 

    public void setVoiceEvaluationDetailed(VoiceEvaluationDetailedEntity voiceEvaluationDetailed) {
        this.voiceEvaluationDetailed = voiceEvaluationDetailed; 
    } 

    public AnonymousStructure_A37B213785A01E3A346293203F02CB01 getFileUploadRecord() {
        return fileUploadRecord;
    } 

    public void setFileUploadRecord(AnonymousStructure_A37B213785A01E3A346293203F02CB01 fileUploadRecord) {
        this.fileUploadRecord = fileUploadRecord; 
    } 

}
