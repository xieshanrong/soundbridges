package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SoundMaterialConfigListStructure {

    public String rewardAmount;

    public String aeaProdName;

    public Long quantity;

    public String materialName;

    public Long remainingQuantity;

    public Long issuedQuantity;

    public String name;

    public String getRewardAmount() {
        return rewardAmount;
    } 

    public void setRewardAmount(String rewardAmount) {
        this.rewardAmount = rewardAmount; 
    } 

    public String getAeaProdName() {
        return aeaProdName;
    } 

    public void setAeaProdName(String aeaProdName) {
        this.aeaProdName = aeaProdName; 
    } 

    public Long getQuantity() {
        return quantity;
    } 

    public void setQuantity(Long quantity) {
        this.quantity = quantity; 
    } 

    public String getMaterialName() {
        return materialName;
    } 

    public void setMaterialName(String materialName) {
        this.materialName = materialName; 
    } 

    public Long getRemainingQuantity() {
        return remainingQuantity;
    } 

    public void setRemainingQuantity(Long remainingQuantity) {
        this.remainingQuantity = remainingQuantity; 
    } 

    public Long getIssuedQuantity() {
        return issuedQuantity;
    } 

    public void setIssuedQuantity(Long issuedQuantity) {
        this.issuedQuantity = issuedQuantity; 
    } 

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

}
