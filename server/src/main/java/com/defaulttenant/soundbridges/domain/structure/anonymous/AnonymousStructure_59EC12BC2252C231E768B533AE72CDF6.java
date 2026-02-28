package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_59EC12BC2252C231E768B533AE72CDF6 {

    public Long materialConfigId;

    public Long bNum;

    public Long readNum;

    public Long getMaterialConfigId() {
        return materialConfigId;
    } 

    public void setMaterialConfigId(Long materialConfigId) {
        this.materialConfigId = materialConfigId; 
    } 

    public Long getBNum() {
        return bNum;
    } 

    public void setBNum(Long bNum) {
        this.bNum = bNum; 
    } 

    public Long getReadNum() {
        return readNum;
    } 

    public void setReadNum(Long readNum) {
        this.readNum = readNum; 
    } 

}
