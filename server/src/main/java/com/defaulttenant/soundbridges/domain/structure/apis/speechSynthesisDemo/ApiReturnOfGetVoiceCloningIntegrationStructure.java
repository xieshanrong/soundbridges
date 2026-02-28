package com.defaulttenant.soundbridges.domain.structure.apis.speechSynthesisDemo; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfGetVoiceCloningIntegrationStructure {

    public String code = "";

    public String codedesc = "";

    public String uid = "";

    public String errorMessage = "";

    public VoiceCloningIntegrationDataStructure data;

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getCodedesc() {
        return codedesc;
    } 

    public void setCodedesc(String codedesc) {
        this.codedesc = codedesc; 
    } 

    public String getUid() {
        return uid;
    } 

    public void setUid(String uid) {
        this.uid = uid; 
    } 

    public String getErrorMessage() {
        return errorMessage;
    } 

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage; 
    } 

    public VoiceCloningIntegrationDataStructure getData() {
        return data;
    } 

    public void setData(VoiceCloningIntegrationDataStructure data) {
        this.data = data; 
    } 

}
