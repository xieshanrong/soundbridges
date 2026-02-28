package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class AccuracyCustomizeControllerDto {

    public String originalText;

    public String recognizedText;

    public String getOriginalText() {
        return originalText;
    } 

    public void setOriginalText(String originalText) {
        this.originalText = originalText; 
    } 

    public String getRecognizedText() {
        return recognizedText;
    } 

    public void setRecognizedText(String recognizedText) {
        this.recognizedText = recognizedText; 
    } 

}
