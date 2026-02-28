package com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfBatchGetDownloadUrlStructure {

    public Boolean success;

    public String code = "";

    public String message = "";

    public FileBatchGetDownloadUrlRspDataStructure data;

    public Boolean getSuccess() {
        return success;
    } 

    public void setSuccess(Boolean success) {
        this.success = success; 
    } 

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getMessage() {
        return message;
    } 

    public void setMessage(String message) {
        this.message = message; 
    } 

    public FileBatchGetDownloadUrlRspDataStructure getData() {
        return data;
    } 

    public void setData(FileBatchGetDownloadUrlRspDataStructure data) {
        this.data = data; 
    } 

}
