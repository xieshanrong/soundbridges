package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_217FF55CC324435D0854B4C9F2E08D12 {

    public Long id;

    public String dictGroupCode;

    public String dictGroupName;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getDictGroupCode() {
        return dictGroupCode;
    } 

    public void setDictGroupCode(String dictGroupCode) {
        this.dictGroupCode = dictGroupCode; 
    } 

    public String getDictGroupName() {
        return dictGroupName;
    } 

    public void setDictGroupName(String dictGroupName) {
        this.dictGroupName = dictGroupName; 
    } 

}
