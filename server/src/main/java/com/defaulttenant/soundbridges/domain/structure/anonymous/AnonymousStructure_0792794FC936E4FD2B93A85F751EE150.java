package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0792794FC936E4FD2B93A85F751EE150 {

    public String numA;

    public Long total;

    public Long conTotal;

    public String getNumA() {
        return numA;
    } 

    public void setNumA(String numA) {
        this.numA = numA; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

    public Long getConTotal() {
        return conTotal;
    } 

    public void setConTotal(Long conTotal) {
        this.conTotal = conTotal; 
    } 

}
