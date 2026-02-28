package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_324B20DF77326A532457DC455C65A921 {

    public Long id;

    public String materialName;

    public MaterTypeEnum category;

    public String cover3;

    public Long progress;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getMaterialName() {
        return materialName;
    } 

    public void setMaterialName(String materialName) {
        this.materialName = materialName; 
    } 

    public MaterTypeEnum getCategory() {
        return category;
    } 

    public void setCategory(MaterTypeEnum category) {
        this.category = category; 
    } 

    public String getCover3() {
        return cover3;
    } 

    public void setCover3(String cover3) {
        this.cover3 = cover3; 
    } 

    public Long getProgress() {
        return progress;
    } 

    public void setProgress(Long progress) {
        this.progress = progress; 
    } 

}
