package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class RecentlyStructureStructure {

    @Label("跟读名")
    public String readingName;

    @Label("进度")
    public String process;

    @Label("秒数")
    public Long sec;

    @Label("次数")
    public Long frequency;

    @Label("图片")
    public String image;

    @Label("分类id")
    public Long cId;

    @Label("分类")
    public MaterTypeEnum cateIndex;

    public String getReadingName() {
        return readingName;
    } 

    public void setReadingName(String readingName) {
        this.readingName = readingName; 
    } 

    public String getProcess() {
        return process;
    } 

    public void setProcess(String process) {
        this.process = process; 
    } 

    public Long getSec() {
        return sec;
    } 

    public void setSec(Long sec) {
        this.sec = sec; 
    } 

    public Long getFrequency() {
        return frequency;
    } 

    public void setFrequency(Long frequency) {
        this.frequency = frequency; 
    } 

    public String getImage() {
        return image;
    } 

    public void setImage(String image) {
        this.image = image; 
    } 

    public Long getCId() {
        return cId;
    } 

    public void setCId(Long cId) {
        this.cId = cId; 
    } 

    public MaterTypeEnum getCateIndex() {
        return cateIndex;
    } 

    public void setCateIndex(MaterTypeEnum cateIndex) {
        this.cateIndex = cateIndex; 
    } 

}
