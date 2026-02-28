package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.enumeration.BannerTypeEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_0215DEA12B1C66D35E920FF68341BD1E {

    public Long id;

    public String name;

    public String imageUrl;

    public String jumpPath;

    public IsUseEnumEnum enableRule;

    public String ruleContent;

    public IsUseEnumEnum enablePromotion;

    public String promotionContent;

    public BannerTypeEnum position;

    public Long sortOrder;

    public Long canParticipate;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public String getImageUrl() {
        return imageUrl;
    } 

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl; 
    } 

    public String getJumpPath() {
        return jumpPath;
    } 

    public void setJumpPath(String jumpPath) {
        this.jumpPath = jumpPath; 
    } 

    public IsUseEnumEnum getEnableRule() {
        return enableRule;
    } 

    public void setEnableRule(IsUseEnumEnum enableRule) {
        this.enableRule = enableRule; 
    } 

    public String getRuleContent() {
        return ruleContent;
    } 

    public void setRuleContent(String ruleContent) {
        this.ruleContent = ruleContent; 
    } 

    public IsUseEnumEnum getEnablePromotion() {
        return enablePromotion;
    } 

    public void setEnablePromotion(IsUseEnumEnum enablePromotion) {
        this.enablePromotion = enablePromotion; 
    } 

    public String getPromotionContent() {
        return promotionContent;
    } 

    public void setPromotionContent(String promotionContent) {
        this.promotionContent = promotionContent; 
    } 

    public BannerTypeEnum getPosition() {
        return position;
    } 

    public void setPosition(BannerTypeEnum position) {
        this.position = position; 
    } 

    public Long getSortOrder() {
        return sortOrder;
    } 

    public void setSortOrder(Long sortOrder) {
        this.sortOrder = sortOrder; 
    } 

    public Long getCanParticipate() {
        return canParticipate;
    } 

    public void setCanParticipate(Long canParticipate) {
        this.canParticipate = canParticipate; 
    } 

}
