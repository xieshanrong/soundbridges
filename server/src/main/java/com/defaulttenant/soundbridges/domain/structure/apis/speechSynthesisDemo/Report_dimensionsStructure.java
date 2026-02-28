package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.math.BigDecimal; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class Report_dimensionsStructure {

    public Long normal_count;

    public BigDecimal normal_avg_score;

    public Long deformation_count;

    public BigDecimal deformation_avg_score;

    public BigDecimal problem_ratio;

    public Long getNormal_count() {
        return normal_count;
    } 

    public void setNormal_count(Long normal_count) {
        this.normal_count = normal_count; 
    } 

    public BigDecimal getNormal_avg_score() {
        return normal_avg_score;
    } 

    public void setNormal_avg_score(BigDecimal normal_avg_score) {
        this.normal_avg_score = normal_avg_score; 
    } 

    public Long getDeformation_count() {
        return deformation_count;
    } 

    public void setDeformation_count(Long deformation_count) {
        this.deformation_count = deformation_count; 
    } 

    public BigDecimal getDeformation_avg_score() {
        return deformation_avg_score;
    } 

    public void setDeformation_avg_score(BigDecimal deformation_avg_score) {
        this.deformation_avg_score = deformation_avg_score; 
    } 

    public BigDecimal getProblem_ratio() {
        return problem_ratio;
    } 

    public void setProblem_ratio(BigDecimal problem_ratio) {
        this.problem_ratio = problem_ratio; 
    } 

}
