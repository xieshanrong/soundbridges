package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class Sm4encryptCBCCustomizeControllerDto {

    public String ivHex;

    public String keyHex;

    public String data;

    public String getIvHex() {
        return ivHex;
    } 

    public void setIvHex(String ivHex) {
        this.ivHex = ivHex; 
    } 

    public String getKeyHex() {
        return keyHex;
    } 

    public void setKeyHex(String keyHex) {
        this.keyHex = keyHex; 
    } 

    public String getData() {
        return data;
    } 

    public void setData(String data) {
        this.data = data; 
    } 

}
