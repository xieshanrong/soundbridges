package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class RealTimeTranslationResultStructure {

    @Label("文本")
    public RealTimeTranslationTextStructure ansStr;

    public String engineErrCode;

    public String engineErrStr;

    public String endFlag;

    public RealTimeTranslationTextStructure getAnsStr() {
        return ansStr;
    } 

    public void setAnsStr(RealTimeTranslationTextStructure ansStr) {
        this.ansStr = ansStr; 
    } 

    public String getEngineErrCode() {
        return engineErrCode;
    } 

    public void setEngineErrCode(String engineErrCode) {
        this.engineErrCode = engineErrCode; 
    } 

    public String getEngineErrStr() {
        return engineErrStr;
    } 

    public void setEngineErrStr(String engineErrStr) {
        this.engineErrStr = engineErrStr; 
    } 

    public String getEndFlag() {
        return endFlag;
    } 

    public void setEndFlag(String endFlag) {
        this.endFlag = endFlag; 
    } 

}
