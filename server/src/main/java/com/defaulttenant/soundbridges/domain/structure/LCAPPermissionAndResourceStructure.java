package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class LCAPPermissionAndResourceStructure {

    @Label("资源描述（资源名称）")
    public String text;

    @Label("资源ID")
    public Long value;

    public String getText() {
        return text;
    } 

    public void setText(String text) {
        this.text = text; 
    } 

    public Long getValue() {
        return value;
    } 

    public void setValue(Long value) {
        this.value = value; 
    } 

}
