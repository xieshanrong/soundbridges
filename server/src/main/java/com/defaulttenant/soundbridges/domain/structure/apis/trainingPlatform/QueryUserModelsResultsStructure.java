package com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class QueryUserModelsResultsStructure {

    public List<QueryUserModelsRspStructure> results = new ArrayList<>();

    public List<QueryUserModelsRspStructure> getResults() {
        return results;
    } 

    public void setResults(List<QueryUserModelsRspStructure> results) {
        this.results = results; 
    } 

}
