package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.IsReadEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_BF368B04FA612EEDC7E86FBC878FC63D {

    public Long chapterId;

    public String content;

    public String contentRole;

    public Long id;

    public IsReadEnumEnum isRead;

    public String roleName;

    public String sort;

    public ZonedDateTime updatedTime;

    public Long getChapterId() {
        return chapterId;
    } 

    public void setChapterId(Long chapterId) {
        this.chapterId = chapterId; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public String getContentRole() {
        return contentRole;
    } 

    public void setContentRole(String contentRole) {
        this.contentRole = contentRole; 
    } 

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public IsReadEnumEnum getIsRead() {
        return isRead;
    } 

    public void setIsRead(IsReadEnumEnum isRead) {
        this.isRead = isRead; 
    } 

    public String getRoleName() {
        return roleName;
    } 

    public void setRoleName(String roleName) {
        this.roleName = roleName; 
    } 

    public String getSort() {
        return sort;
    } 

    public void setSort(String sort) {
        this.sort = sort; 
    } 

    public ZonedDateTime getUpdatedTime() {
        return updatedTime;
    } 

    public void setUpdatedTime(ZonedDateTime updatedTime) {
        this.updatedTime = updatedTime; 
    } 

}
