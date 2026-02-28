package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfAnalysisReportStructure {

    public String status = "";

    public Long total_chars;

    public String type = "";

    public Map<String, Report_dimensionsStructure> dimensions = new HashMap<>();

    public List<Report_worst_casesStructure> worst_cases = new ArrayList<>();

    public String getStatus() {
        return status;
    } 

    public void setStatus(String status) {
        this.status = status; 
    } 

    public Long getTotal_chars() {
        return total_chars;
    } 

    public void setTotal_chars(Long total_chars) {
        this.total_chars = total_chars; 
    } 

    public String getType() {
        return type;
    } 

    public void setType(String type) {
        this.type = type; 
    } 

    public Map<String, Report_dimensionsStructure> getDimensions() {
        return dimensions;
    } 

    public void setDimensions(Map<String, Report_dimensionsStructure> dimensions) {
        this.dimensions = dimensions; 
    } 

    public List<Report_worst_casesStructure> getWorst_cases() {
        return worst_cases;
    } 

    public void setWorst_cases(List<Report_worst_casesStructure> worst_cases) {
        this.worst_cases = worst_cases; 
    } 

}
