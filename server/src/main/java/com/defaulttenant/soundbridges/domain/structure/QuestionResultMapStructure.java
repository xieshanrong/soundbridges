package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class QuestionResultMapStructure {

    public String desc;

    public String activateIcon;

    public String icon;

    public String code;

    public String getDesc() {
        return desc;
    } 

    public void setDesc(String desc) {
        this.desc = desc; 
    } 

    public String getActivateIcon() {
        return activateIcon;
    } 

    public void setActivateIcon(String activateIcon) {
        this.activateIcon = activateIcon; 
    } 

    public String getIcon() {
        return icon;
    } 

    public void setIcon(String icon) {
        this.icon = icon; 
    } 

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

}
