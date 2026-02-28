package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonProperty; 
import java.math.BigDecimal; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class Report_char_detailsStructure {

    @JsonProperty("char")
    public String char1;

    public String TargetInitial;

    public BigDecimal TargetInitialScore;

    public String PredictedInitial;

    public BigDecimal PredictedInitialScore;

    public String TargetFinal;

    public BigDecimal TargetFinalScore;

    public String PredictedFinal;

    public BigDecimal PredictedFinalScore;

    public String getChar1() {
        return char1;
    } 

    public void setChar1(String char1) {
        this.char1 = char1; 
    } 

    public String getTargetInitial() {
        return TargetInitial;
    } 

    public void setTargetInitial(String TargetInitial) {
        this.TargetInitial = TargetInitial; 
    } 

    public BigDecimal getTargetInitialScore() {
        return TargetInitialScore;
    } 

    public void setTargetInitialScore(BigDecimal TargetInitialScore) {
        this.TargetInitialScore = TargetInitialScore; 
    } 

    public String getPredictedInitial() {
        return PredictedInitial;
    } 

    public void setPredictedInitial(String PredictedInitial) {
        this.PredictedInitial = PredictedInitial; 
    } 

    public BigDecimal getPredictedInitialScore() {
        return PredictedInitialScore;
    } 

    public void setPredictedInitialScore(BigDecimal PredictedInitialScore) {
        this.PredictedInitialScore = PredictedInitialScore; 
    } 

    public String getTargetFinal() {
        return TargetFinal;
    } 

    public void setTargetFinal(String TargetFinal) {
        this.TargetFinal = TargetFinal; 
    } 

    public BigDecimal getTargetFinalScore() {
        return TargetFinalScore;
    } 

    public void setTargetFinalScore(BigDecimal TargetFinalScore) {
        this.TargetFinalScore = TargetFinalScore; 
    } 

    public String getPredictedFinal() {
        return PredictedFinal;
    } 

    public void setPredictedFinal(String PredictedFinal) {
        this.PredictedFinal = PredictedFinal; 
    } 

    public BigDecimal getPredictedFinalScore() {
        return PredictedFinalScore;
    } 

    public void setPredictedFinalScore(BigDecimal PredictedFinalScore) {
        this.PredictedFinalScore = PredictedFinalScore; 
    } 

}
