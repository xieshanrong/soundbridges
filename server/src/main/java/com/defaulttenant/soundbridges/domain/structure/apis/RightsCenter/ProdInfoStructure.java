package com.defaulttenant.soundbridges.domain.structure.apis.RightsCenter; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ProdInfoStructure {

    public Long prodId;

    public String prodName;

    public String serverNum;

    public Long quantity;

    public Long getProdId() {
        return prodId;
    } 

    public void setProdId(Long prodId) {
        this.prodId = prodId; 
    } 

    public String getProdName() {
        return prodName;
    } 

    public void setProdName(String prodName) {
        this.prodName = prodName; 
    } 

    public String getServerNum() {
        return serverNum;
    } 

    public void setServerNum(String serverNum) {
        this.serverNum = serverNum; 
    } 

    public Long getQuantity() {
        return quantity;
    } 

    public void setQuantity(Long quantity) {
        this.quantity = quantity; 
    } 

}
