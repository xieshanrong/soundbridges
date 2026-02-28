package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.math.BigDecimal; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class VoiceEvaluationStructureStructure {

    @Label("响应码")
    public String code;

    @Label("响应消息")
    public String msg;

    @Label("字符列表")
    public List<String> pycharList = new ArrayList<>();

    @Label("字符记录数据id列表")
    public List<Long> vedIdList = new ArrayList<>();

    @Label("实际识别文本（ASR 结果）")
    public String recognized_text;

    @Label("分数列表")
    public List<BigDecimal> overallScoreList = new ArrayList<>();

    @Label("当前音频检测是否合格")
    public String lengthCheck;

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public List<String> getPycharList() {
        return pycharList;
    } 

    public void setPycharList(List<String> pycharList) {
        this.pycharList = pycharList; 
    } 

    public List<Long> getVedIdList() {
        return vedIdList;
    } 

    public void setVedIdList(List<Long> vedIdList) {
        this.vedIdList = vedIdList; 
    } 

    public String getRecognized_text() {
        return recognized_text;
    } 

    public void setRecognized_text(String recognized_text) {
        this.recognized_text = recognized_text; 
    } 

    public List<BigDecimal> getOverallScoreList() {
        return overallScoreList;
    } 

    public void setOverallScoreList(List<BigDecimal> overallScoreList) {
        this.overallScoreList = overallScoreList; 
    } 

    public String getLengthCheck() {
        return lengthCheck;
    } 

    public void setLengthCheck(String lengthCheck) {
        this.lengthCheck = lengthCheck; 
    } 

}
