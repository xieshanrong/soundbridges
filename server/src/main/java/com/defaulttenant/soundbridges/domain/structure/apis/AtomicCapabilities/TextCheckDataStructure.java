package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TextCheckDataStructure {

    public Long type;

    public String typeDesc;

    public Long subType;

    public String subTypeDesc;

    public TextCheckHitsStructure hits;

    public Long getType() {
        return type;
    } 

    public void setType(Long type) {
        this.type = type; 
    } 

    public String getTypeDesc() {
        return typeDesc;
    } 

    public void setTypeDesc(String typeDesc) {
        this.typeDesc = typeDesc; 
    } 

    public Long getSubType() {
        return subType;
    } 

    public void setSubType(Long subType) {
        this.subType = subType; 
    } 

    public String getSubTypeDesc() {
        return subTypeDesc;
    } 

    public void setSubTypeDesc(String subTypeDesc) {
        this.subTypeDesc = subTypeDesc; 
    } 

    public TextCheckHitsStructure getHits() {
        return hits;
    } 

    public void setHits(TextCheckHitsStructure hits) {
        this.hits = hits; 
    } 

}
