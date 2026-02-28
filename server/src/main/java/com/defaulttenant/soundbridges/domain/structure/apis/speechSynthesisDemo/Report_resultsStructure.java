package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class Report_resultsStructure {

    public String filename;

    public String status;

    public String text;

    public String recognized_text;

    public List<Report_char_detailsStructure> char_details = new ArrayList<>();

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

    public List<Report_char_detailsStructure> getChar_details() {
        return char_details;
    } 

    public void setChar_details(List<Report_char_detailsStructure> char_details) {
        this.char_details = char_details; 
    } 

}
