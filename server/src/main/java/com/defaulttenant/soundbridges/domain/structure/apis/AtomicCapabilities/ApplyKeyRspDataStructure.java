package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApplyKeyRspDataStructure {

    public String responseID;

    public String codeDesc;

    public String clientCode;

    public String key;

    public String seq;

    public String createDate;

    public String expiryDate;

    public String getResponseID() {
        return responseID;
    } 

    public void setResponseID(String responseID) {
        this.responseID = responseID; 
    } 

    public String getCodeDesc() {
        return codeDesc;
    } 

    public void setCodeDesc(String codeDesc) {
        this.codeDesc = codeDesc; 
    } 

    public String getClientCode() {
        return clientCode;
    } 

    public void setClientCode(String clientCode) {
        this.clientCode = clientCode; 
    } 

    public String getKey() {
        return key;
    } 

    public void setKey(String key) {
        this.key = key; 
    } 

    public String getSeq() {
        return seq;
    } 

    public void setSeq(String seq) {
        this.seq = seq; 
    } 

    public String getCreateDate() {
        return createDate;
    } 

    public void setCreateDate(String createDate) {
        this.createDate = createDate; 
    } 

    public String getExpiryDate() {
        return expiryDate;
    } 

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate; 
    } 

}
