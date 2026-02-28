package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonProperty; 
import java.math.BigDecimal; 
import java.util.HashMap; 
import java.util.Map; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class Report_worst_casesStructure {

    public String dimension;

    public String description;

    public BigDecimal score;

    @JsonProperty("char")
    public String char1;

    public Map<String, String> target = new HashMap<>();

    public Map<String, String> recognized = new HashMap<>();

    public String file;

    public String text;

    public String recognized_text;

    public Long char_index;

    public String getDimension() {
        return dimension;
    } 

    public void setDimension(String dimension) {
        this.dimension = dimension; 
    } 

    public String getDescription() {
        return description;
    } 

    public void setDescription(String description) {
        this.description = description; 
    } 

    public BigDecimal getScore() {
        return score;
    } 

    public void setScore(BigDecimal score) {
        this.score = score; 
    } 

    public String getChar1() {
        return char1;
    } 

    public void setChar1(String char1) {
        this.char1 = char1; 
    } 

    public Map<String, String> getTarget() {
        return target;
    } 

    public void setTarget(Map<String, String> target) {
        this.target = target; 
    } 

    public Map<String, String> getRecognized() {
        return recognized;
    } 

    public void setRecognized(Map<String, String> recognized) {
        this.recognized = recognized; 
    } 

    public String getFile() {
        return file;
    } 

    public void setFile(String file) {
        this.file = file; 
    } 

    public String getText() {
        return text;
    } 

    public void setText(String text) {
        this.text = text; 
    } 

    public String getRecognized_text() {
        return recognized_text;
    } 

    public void setRecognized_text(String recognized_text) {
        this.recognized_text = recognized_text; 
    } 

    public Long getChar_index() {
        return char_index;
    } 

    public void setChar_index(Long char_index) {
        this.char_index = char_index; 
    } 

}
