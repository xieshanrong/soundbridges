package com.defaulttenant.soundbridges.domain.structure.apis.AudioEvaluation; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonProperty; 
import java.math.BigDecimal; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class Assessment_resp_chardetailsStructure {

    @JsonProperty("char")
    public String char1;

    public String TargetInitial;

    public BigDecimal TargetInitialScore;

    public String TargetFinal;

    public BigDecimal TargetFinalScore;

    public String TargetTone;

    public BigDecimal TargetToneScore;

    public String PredictedInitial;

    public BigDecimal PredictedInitialScore;

    public String PredictedFinal;

    public BigDecimal PredictedFinalScore;

    public String PredictedTone;

    public BigDecimal PredictedToneScore;

    public BigDecimal InitialScore;

    public BigDecimal FinalScore;

    public BigDecimal ToneScore;

    public BigDecimal OverallScore;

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

    public String getTargetTone() {
        return TargetTone;
    } 

    public void setTargetTone(String TargetTone) {
        this.TargetTone = TargetTone; 
    } 

    public BigDecimal getTargetToneScore() {
        return TargetToneScore;
    } 

    public void setTargetToneScore(BigDecimal TargetToneScore) {
        this.TargetToneScore = TargetToneScore; 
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

    public String getPredictedTone() {
        return PredictedTone;
    } 

    public void setPredictedTone(String PredictedTone) {
        this.PredictedTone = PredictedTone; 
    } 

    public BigDecimal getPredictedToneScore() {
        return PredictedToneScore;
    } 

    public void setPredictedToneScore(BigDecimal PredictedToneScore) {
        this.PredictedToneScore = PredictedToneScore; 
    } 

    public BigDecimal getInitialScore() {
        return InitialScore;
    } 

    public void setInitialScore(BigDecimal InitialScore) {
        this.InitialScore = InitialScore; 
    } 

    public BigDecimal getFinalScore() {
        return FinalScore;
    } 

    public void setFinalScore(BigDecimal FinalScore) {
        this.FinalScore = FinalScore; 
    } 

    public BigDecimal getToneScore() {
        return ToneScore;
    } 

    public void setToneScore(BigDecimal ToneScore) {
        this.ToneScore = ToneScore; 
    } 

    public BigDecimal getOverallScore() {
        return OverallScore;
    } 

    public void setOverallScore(BigDecimal OverallScore) {
        this.OverallScore = OverallScore; 
    } 

}
