package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class DowloadParamStructure {

    public Long resultCode;

    public String desc;

    public List<StringResultStructure> string = new ArrayList<>();

    public String url;

    public Long getResultCode() {
        return resultCode;
    } 

    public void setResultCode(Long resultCode) {
        this.resultCode = resultCode; 
    } 

    public String getDesc() {
        return desc;
    } 

    public void setDesc(String desc) {
        this.desc = desc; 
    } 

    public List<StringResultStructure> getString() {
        return string;
    } 

    public void setString(List<StringResultStructure> string) {
        this.string = string; 
    } 

    public String getUrl() {
        return url;
    } 

    public void setUrl(String url) {
        this.url = url; 
    } 

}
