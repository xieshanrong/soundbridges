package com.defaulttenant.soundbridges.domain.structure.apis.AudioEvaluation; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class Assessment_resp_reviewResultsStructure {

    public String filename;

    public String status;

    public String text;

    public String recognized_text;

    public String error;

    public String length_check;

    public List<Assessment_resp_chardetailsStructure> char_details = new ArrayList<>();

    public String getFilename() {
        return filename;
    } 

    public void setFilename(String filename) {
        this.filename = filename; 
    } 

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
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

    public String getError() {
        return error;
    } 

    public void setError(String error) {
        this.error = error; 
    } 

    public String getLength_check() {
        return length_check;
    } 

    public void setLength_check(String length_check) {
        this.length_check = length_check; 
    } 

    public List<Assessment_resp_chardetailsStructure> getChar_details() {
        return char_details;
    } 

    public void setChar_details(List<Assessment_resp_chardetailsStructure> char_details) {
        this.char_details = char_details; 
    } 

}
