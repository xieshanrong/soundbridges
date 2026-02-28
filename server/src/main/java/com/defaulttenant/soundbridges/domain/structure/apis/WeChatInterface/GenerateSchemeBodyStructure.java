package com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GenerateSchemeBodyStructure {

    public JumpWxaStructure jump_wxa;

    public Long expire_time;

    public Long expire_type;

    public Long expire_interval;

    public Boolean is_expire;

    public JumpWxaStructure getJump_wxa() {
        return jump_wxa;
    } 

    public void setJump_wxa(JumpWxaStructure jump_wxa) {
        this.jump_wxa = jump_wxa; 
    } 

    public Long getExpire_time() {
        return expire_time;
    } 

    public void setExpire_time(Long expire_time) {
        this.expire_time = expire_time; 
    } 

    public Long getExpire_type() {
        return expire_type;
    } 

    public void setExpire_type(Long expire_type) {
        this.expire_type = expire_type; 
    } 

    public Long getExpire_interval() {
        return expire_interval;
    } 

    public void setExpire_interval(Long expire_interval) {
        this.expire_interval = expire_interval; 
    } 

    public Boolean getIs_expire() {
        return is_expire;
    } 

    public void setIs_expire(Boolean is_expire) {
        this.is_expire = is_expire; 
    } 

}
