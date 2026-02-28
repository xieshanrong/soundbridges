package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AddCateQuickObjStructure {

    @Label("分类名")
    public String name;

    @Label("分类id")
    public Long cateId;

    public List<AddCateContentObjStructure> contentList = new ArrayList<>();

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public Long getCateId() {
        return cateId;
    } 

    public void setCateId(Long cateId) {
        this.cateId = cateId; 
    } 

    public List<AddCateContentObjStructure> getContentList() {
        return contentList;
    } 

    public void setContentList(List<AddCateContentObjStructure> contentList) {
        this.contentList = contentList; 
    } 

}
