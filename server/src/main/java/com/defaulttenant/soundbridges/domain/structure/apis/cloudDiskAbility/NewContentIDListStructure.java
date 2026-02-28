package com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class NewContentIDListStructure {

    public String length;

    public List<NewContentStructure> newContent = new ArrayList<>();

    public String getLength() {
        return length;
    } 

    public void setLength(String length) {
        this.length = length; 
    } 

    public List<NewContentStructure> getNewContent() {
        return newContent;
    } 

    public void setNewContent(List<NewContentStructure> newContent) {
        this.newContent = newContent; 
    } 

}
