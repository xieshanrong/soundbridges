package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class NumStructureStructure {

    public MaterStructureStructure readingMaterialCategory;

    public Long num;

    public ZonedDateTime updateTime;

    public MaterStructureStructure getReadingMaterialCategory() {
        return readingMaterialCategory;
    } 

    public void setReadingMaterialCategory(MaterStructureStructure readingMaterialCategory) {
        this.readingMaterialCategory = readingMaterialCategory; 
    } 

    public Long getNum() {
        return num;
    } 

    public void setNum(Long num) {
        this.num = num; 
    } 

    public ZonedDateTime getUpdateTime() {
        return updateTime;
    } 

    public void setUpdateTime(ZonedDateTime updateTime) {
        this.updateTime = updateTime; 
    } 

}
