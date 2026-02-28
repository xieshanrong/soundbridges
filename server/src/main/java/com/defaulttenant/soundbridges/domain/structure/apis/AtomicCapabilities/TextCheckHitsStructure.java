package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TextCheckHitsStructure {

    public String datasetName;

    public List<String> wordHitDetails = new ArrayList<>();

    public String getDatasetName() {
        return datasetName;
    } 

    public void setDatasetName(String datasetName) {
        this.datasetName = datasetName; 
    } 

    public List<String> getWordHitDetails() {
        return wordHitDetails;
    } 

    public void setWordHitDetails(List<String> wordHitDetails) {
        this.wordHitDetails = wordHitDetails; 
    } 

}
