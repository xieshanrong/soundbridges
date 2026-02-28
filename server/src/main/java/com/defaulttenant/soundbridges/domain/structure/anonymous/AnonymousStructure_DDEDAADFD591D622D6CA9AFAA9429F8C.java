package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_DDEDAADFD591D622D6CA9AFAA9429F8C {

    public String userid;

    public ZonedDateTime max_createtime;

    public String getUserid() {
        return userid;
    } 

    public void setUserid(String userid) {
        this.userid = userid; 
    } 

    public ZonedDateTime getMax_createtime() {
        return max_createtime;
    } 

    public void setMax_createtime(ZonedDateTime max_createtime) {
        this.max_createtime = max_createtime; 
    } 

}
