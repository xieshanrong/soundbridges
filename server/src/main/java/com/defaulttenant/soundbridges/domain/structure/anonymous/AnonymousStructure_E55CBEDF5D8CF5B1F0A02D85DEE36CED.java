package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.Self_directedPracticeRecordEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED {

    public Self_directedPracticeRecordEntity self_directedPracticeRecord;

    public Self_directedPracticeRecordEntity getSelf_directedPracticeRecord() {
        return self_directedPracticeRecord;
    } 

    public void setSelf_directedPracticeRecord(Self_directedPracticeRecordEntity self_directedPracticeRecord) {
        this.self_directedPracticeRecord = self_directedPracticeRecord; 
    } 

}
