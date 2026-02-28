package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.TextToSpeechRecordingEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8DDF63ECEF9E2859D964FC71B21CF287 {

    public TextToSpeechRecordingEntity textToSpeechRecording;

    public TextToSpeechRecordingEntity getTextToSpeechRecording() {
        return textToSpeechRecording;
    } 

    public void setTextToSpeechRecording(TextToSpeechRecordingEntity textToSpeechRecording) {
        this.textToSpeechRecording = textToSpeechRecording; 
    } 

}
