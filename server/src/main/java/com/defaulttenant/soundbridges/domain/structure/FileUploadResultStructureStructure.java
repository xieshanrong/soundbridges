package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FileUploadResultStructureStructure {

    public String code;

    public String success;

    public String msg;

    public String result;

    public String filePath;

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getSuccess() {
        return success;
    } 

    public void setSuccess(String success) {
        this.success = success; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public String getResult() {
        return result;
    } 

    public void setResult(String result) {
        this.result = result; 
    } 

    public String getFilePath() {
        return filePath;
    } 

    public void setFilePath(String filePath) {
        this.filePath = filePath; 
    } 

}
