package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6A327733266B36A105D4C97608CF014B {

    public Long id;

    public Long category_id;

    public String content;

    public ZonedDateTime updatedTime;

    public String pinyin;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public Long getCategory_id() {
        return category_id;
    } 

    public void setCategory_id(Long category_id) {
        this.category_id = category_id; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public ZonedDateTime getUpdatedTime() {
        return updatedTime;
    } 

    public void setUpdatedTime(ZonedDateTime updatedTime) {
        this.updatedTime = updatedTime; 
    } 

    public String getPinyin() {
        return pinyin;
    } 

    public void setPinyin(String pinyin) {
        this.pinyin = pinyin; 
    } 

}
