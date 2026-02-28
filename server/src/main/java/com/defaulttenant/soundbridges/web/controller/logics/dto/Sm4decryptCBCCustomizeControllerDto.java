package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class Sm4decryptCBCCustomizeControllerDto {

    public String ivHex;

    public String encryptedBase64;

    public String keyHex;

    public String getIvHex() {
        return ivHex;
    } 

    public void setIvHex(String ivHex) {
        this.ivHex = ivHex; 
    } 

    public String getEncryptedBase64() {
        return encryptedBase64;
    } 

    public void setEncryptedBase64(String encryptedBase64) {
        this.encryptedBase64 = encryptedBase64; 
    } 

    public String getKeyHex() {
        return keyHex;
    } 

    public void setKeyHex(String keyHex) {
        this.keyHex = keyHex; 
    } 

}
