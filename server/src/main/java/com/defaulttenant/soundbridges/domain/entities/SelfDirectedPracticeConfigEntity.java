package com.defaulttenant.soundbridges.domain.entities; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.config.DateTimeFormatConfiguration; 
import com.defaulttenant.soundbridges.domain.enumeration.ArticleTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.PhraseTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.SelfDirectedPracticeTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.SentenceTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TemplateEnabledEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.fasterxml.jackson.annotation.JsonFormat; 
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import javax.validation.constraints.NotNull; 

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SelfDirectedPracticeConfigEntity {

    @Label("主键")
    @NotNull
    public Long id;

    @Label("创建时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime createdTime;

    @Label("更新时间")
    @JsonFormat(pattern = DateTimeFormatConfiguration.ZONED_DATETIME_FORMAT,timezone = DateTimeFormatConfiguration.DEFAULT_TIMEZONE)
    public ZonedDateTime updatedTime;

    @Label("创建者")
    public String createdBy;

    @Label("更新者")
    public String updatedBy;

    @Label("训练类型")
    public SelfDirectedPracticeTypeEnum type;

    @Label("名称")
    public String name;

    @Label("拼音示意")
    public String pinyin;

    @Label("系统反馈文案")
    public String feedback;

    @Label("图片地址")
    public String picUrl;

    @Label("得分")
    public Long score;

    @Label("状态")
    public TemplateEnabledEnumEnum status;

    @Label("词组类型")
    public PhraseTypeEnum phraseType;

    @Label("句子类型")
    public SentenceTypeEnum sentenceType;

    @Label("文章类型")
    public ArticleTypeEnum articleType;

    @Label("标题")
    public String title;

    @Label("内容")
    public String content;

    @Label("古诗内容列表")
    public List<String> poemContentList = new ArrayList<>();

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public ZonedDateTime getCreatedTime() {
        return createdTime;
    } 

    public void setCreatedTime(ZonedDateTime createdTime) {
        this.createdTime = createdTime; 
    } 

    public ZonedDateTime getUpdatedTime() {
        return updatedTime;
    } 

    public void setUpdatedTime(ZonedDateTime updatedTime) {
        this.updatedTime = updatedTime; 
    } 

    public String getCreatedBy() {
        return createdBy;
    } 

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy; 
    } 

    public String getUpdatedBy() {
        return updatedBy;
    } 

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy; 
    } 

    public SelfDirectedPracticeTypeEnum getType() {
        return type;
    } 

    public void setType(SelfDirectedPracticeTypeEnum type) {
        this.type = type; 
    } 

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public String getPinyin() {
        return pinyin;
    } 

    public void setPinyin(String pinyin) {
        this.pinyin = pinyin; 
    } 

    public String getFeedback() {
        return feedback;
    } 

    public void setFeedback(String feedback) {
        this.feedback = feedback; 
    } 

    public String getPicUrl() {
        return picUrl;
    } 

    public void setPicUrl(String picUrl) {
        this.picUrl = picUrl; 
    } 

    public Long getScore() {
        return score;
    } 

    public void setScore(Long score) {
        this.score = score; 
    } 

    public TemplateEnabledEnumEnum getStatus() {
        return status;
    } 

    public void setStatus(TemplateEnabledEnumEnum status) {
        this.status = status; 
    } 

    public PhraseTypeEnum getPhraseType() {
        return phraseType;
    } 

    public void setPhraseType(PhraseTypeEnum phraseType) {
        this.phraseType = phraseType; 
    } 

    public SentenceTypeEnum getSentenceType() {
        return sentenceType;
    } 

    public void setSentenceType(SentenceTypeEnum sentenceType) {
        this.sentenceType = sentenceType; 
    } 

    public ArticleTypeEnum getArticleType() {
        return articleType;
    } 

    public void setArticleType(ArticleTypeEnum articleType) {
        this.articleType = articleType; 
    } 

    public String getTitle() {
        return title;
    } 

    public void setTitle(String title) {
        this.title = title; 
    } 

    public String getContent() {
        return content;
    } 

    public void setContent(String content) {
        this.content = content; 
    } 

    public List<String> getPoemContentList() {
        return poemContentList;
    } 

    public void setPoemContentList(List<String> poemContentList) {
        this.poemContentList = poemContentList; 
    } 

}
