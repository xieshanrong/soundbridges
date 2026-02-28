package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F37680FD6B0716657AAC67620202E3B3 {

    public Long id;

    public String templateId;

    public String phone;

    public String phoneStr;

    public String userId;

    public String displayName;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getTemplateId() {
        return templateId;
    } 

    public void setTemplateId(String templateId) {
        this.templateId = templateId; 
    } 

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public String getPhoneStr() {
        return phoneStr;
    } 

    public void setPhoneStr(String phoneStr) {
        this.phoneStr = phoneStr; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getDisplayName() {
        return displayName;
    } 

    public void setDisplayName(String displayName) {
        this.displayName = displayName; 
    } 

}
