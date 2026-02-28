package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_97EC8E2B34A721F62683685986E031A3; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FileUploadRecordRspStructure {

    public String resultCode;

    public List<AnonymousStructure_97EC8E2B34A721F62683685986E031A3> rspData = new ArrayList<>();

    public String msg;

    public String getResultCode() {
        return resultCode;
    } 

    public void setResultCode(String resultCode) {
        this.resultCode = resultCode; 
    } 

    public List<AnonymousStructure_97EC8E2B34A721F62683685986E031A3> getRspData() {
        return rspData;
    } 

    public void setRspData(List<AnonymousStructure_97EC8E2B34A721F62683685986E031A3> rspData) {
        this.rspData = rspData; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

}
