package com.defaulttenant.soundbridges.domain.structure.apis.HI_TrasPA; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonProperty; 
import java.math.BigDecimal; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SingleScoreStructure {

    public BigDecimal embedding_score;

    public BigDecimal similarity_score;

    public BigDecimal total_score;

    @JsonProperty("response")
    public String response1;

    public String label;

    public BigDecimal getEmbedding_score() {
        return embedding_score;
    } 

    public void setEmbedding_score(BigDecimal embedding_score) {
        this.embedding_score = embedding_score; 
    } 

    public BigDecimal getSimilarity_score() {
        return similarity_score;
    } 

    public void setSimilarity_score(BigDecimal similarity_score) {
        this.similarity_score = similarity_score; 
    } 

    public BigDecimal getTotal_score() {
        return total_score;
    } 

    public void setTotal_score(BigDecimal total_score) {
        this.total_score = total_score; 
    } 

    public String getResponse1() {
        return response1;
    } 

    public void setResponse1(String response1) {
        this.response1 = response1; 
    } 

    public String getLabel() {
        return label;
    } 

    public void setLabel(String label) {
        this.label = label; 
    } 

}
