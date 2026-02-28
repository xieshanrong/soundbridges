package com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GetShortLinkBodyStructure {

    public String page_url;

    public String page_title;

    public Boolean is_permanent;

    public String getPage_url() {
        return page_url;
    } 

    public void setPage_url(String page_url) {
        this.page_url = page_url; 
    } 

    public String getPage_title() {
        return page_title;
    } 

    public void setPage_title(String page_title) {
        this.page_title = page_title; 
    } 

    public Boolean getIs_permanent() {
        return is_permanent;
    } 

    public void setIs_permanent(Boolean is_permanent) {
        this.is_permanent = is_permanent; 
    } 

}
