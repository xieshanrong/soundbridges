package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.ZonedDateTime; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_09836C5E2DEFA33EBE131C8DCF06132E {

    public Long id;

    public ZonedDateTime createdTime;

    public Long quantity;

    public Long remainingQuantity;

    public String prodName;

    public String amount;

    public Long issuedQuantity;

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

    public Long getQuantity() {
        return quantity;
    } 

    public void setQuantity(Long quantity) {
        this.quantity = quantity; 
    } 

    public Long getRemainingQuantity() {
        return remainingQuantity;
    } 

    public void setRemainingQuantity(Long remainingQuantity) {
        this.remainingQuantity = remainingQuantity; 
    } 

    public String getProdName() {
        return prodName;
    } 

    public void setProdName(String prodName) {
        this.prodName = prodName; 
    } 

    public String getAmount() {
        return amount;
    } 

    public void setAmount(String amount) {
        this.amount = amount; 
    } 

    public Long getIssuedQuantity() {
        return issuedQuantity;
    } 

    public void setIssuedQuantity(Long issuedQuantity) {
        this.issuedQuantity = issuedQuantity; 
    } 

}
