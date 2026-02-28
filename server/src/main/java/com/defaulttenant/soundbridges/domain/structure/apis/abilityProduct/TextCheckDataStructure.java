package com.defaulttenant.soundbridges.domain.structure.apis.abilityProduct; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TextCheckDataStructure {

    public Long type;

    public String typeDesc;

    public Long subType;

    public String subTypeDesc;

    public List<TextCheckHitsStructure> hits = new ArrayList<>();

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

    public List<TextCheckHitsStructure> getHits() {
        return hits;
    } 

    public void setHits(List<TextCheckHitsStructure> hits) {
        this.hits = hits; 
    } 

}
